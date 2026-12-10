package com.kisanai.app

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.font.FontSynthesis
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.Role
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.draw.shadow
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable fun Panel(modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) {
    Card(modifier = modifier.fillMaxWidth(), shape = Design.cardRadius, border = BorderStroke(1.dp, Design.border),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp), content = content)
    }
}
private fun actionIcon(label: String): ImageVector? = when(label) {
    "Camera" -> Icons.Rounded.PhotoCamera; "Gallery" -> Icons.Rounded.PhotoLibrary
    "Diagnose with AI" -> Icons.Rounded.DocumentScanner; "Save changes", "Save post" -> Icons.Rounded.CheckCircleOutline
    "Delete", "Clear all saved data" -> Icons.Rounded.DeleteOutline; "Share to Community" -> Icons.Rounded.Share
    "Edit" -> Icons.Rounded.Edit; "+ New post" -> Icons.Rounded.Add; "Send" -> Icons.Rounded.Send
    "Calculate" -> Icons.Rounded.Calculate; "Add photo (optional)" -> Icons.Rounded.AddPhotoAlternate; "Remove sample photo" -> Icons.Rounded.HideImage
    else -> null
}
@Composable private fun ActionContent(label: String) {
    actionIcon(label)?.let { Icon(it, null, Modifier.size(20.dp)); Spacer(Modifier.width(7.dp)) }
    Text(label, fontWeight = FontWeight.SemiBold, style = MaterialTheme.typography.labelLarge, textAlign = androidx.compose.ui.text.style.TextAlign.Center)
}
@Composable fun Action(label: String, onClick: () -> Unit, modifier: Modifier = Modifier, kind: String = "primary") {
    val m = modifier.heightIn(min = 48.dp)
    if (kind == "outline" || kind == "danger") {
        val color = if (kind == "danger") Design.error else Design.forest
        OutlinedButton(onClick, m, shape = Design.radius, border = BorderStroke(1.dp, if(kind=="danger") Design.error.copy(alpha=.35f) else Design.border), contentPadding = PaddingValues(horizontal=10.dp, vertical=10.dp), colors = ButtonDefaults.outlinedButtonColors(contentColor = color, containerColor = Color.White)) { ActionContent(label) }
    } else {
        val fg = if(kind=="accent") Design.ink else Color.White
        Box(m.clip(Design.radius).background(if(kind=="accent") Design.amberGradient else Design.actionGradient).clickable(role=Role.Button,onClick=onClick).padding(horizontal=10.dp,vertical=12.dp), contentAlignment=Alignment.Center) {
            CompositionLocalProvider(LocalContentColor provides fg) { Row(verticalAlignment=Alignment.CenterVertically) { ActionContent(label) } }
        }
    }
}
@Composable fun Field(label: String, value: String, change: (String) -> Unit, modifier: Modifier = Modifier, error: String? = null, lines: Int = 1) {
    OutlinedTextField(value, change, modifier.fillMaxWidth(), label = {Text(label)}, singleLine = lines == 1, minLines = lines,
        leadingIcon = if(label.startsWith("Search")) {{Icon(Icons.Rounded.Search,null,tint=Design.muted)}} else null, isError = error != null, supportingText = if(error != null) {{Text(error)}} else null, shape = Design.radius)
}
@Composable fun Choice(label: String, value: String, options: List<String>, onChange: (String) -> Unit, modifier: Modifier = Modifier) {
    var open by remember { mutableStateOf(false) }
    Column(modifier) {
        Text(label, style = MaterialTheme.typography.bodySmall, color = Design.muted)
        Box {
            OutlinedButton(onClick = {open = true}, modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp), shape = Design.radius, border = BorderStroke(1.dp,Design.border)) {
                Text(value, Modifier.weight(1f), color = Design.ink); Icon(Icons.Rounded.KeyboardArrowDown,null,Modifier.size(20.dp),tint=Design.forest)
            }
            DropdownMenu(expanded = open, onDismissRequest = {open=false}) { options.forEach { option -> DropdownMenuItem(text = {Text(option)}, onClick = {onChange(option);open=false}) } }
        }
    }
}
@Composable fun Tag(label: String) {
    val bg = when(label) {"Moderate" -> Color(0xFFFFF1CF); "Severe" -> Color(0xFFFCE7E5); else -> Design.pale}
    val fg = when(label) {"Moderate" -> Color(0xFF805000); "Severe" -> Design.error; else -> Design.forest}
    Surface(color = bg, shape = CircleShape) { Row(Modifier.padding(horizontal=10.dp,vertical=5.dp), verticalAlignment=Alignment.CenterVertically, horizontalArrangement=Arrangement.spacedBy(5.dp)) { Box(Modifier.size(6.dp).background(fg,CircleShape));Text(label,fontSize=12.sp,fontWeight=FontWeight.SemiBold,color=fg) } }
}
@Composable fun Photo(id: Int, description: String, modifier: Modifier = Modifier) { Image(painterResource(id), description, modifier.clip(Design.radius), contentScale = ContentScale.Crop) }
@Composable fun Heading(text: String) { Text(text, style = MaterialTheme.typography.titleMedium) }
@Composable fun Note(text: String) { Text(text, style=MaterialTheme.typography.bodyMedium, color=Design.muted) }
@Composable fun Empty(message: String) { Panel { Column(Modifier.fillMaxWidth().padding(12.dp),horizontalAlignment=Alignment.CenterHorizontally,verticalArrangement=Arrangement.spacedBy(8.dp)) { IconTile(Icons.Rounded.Search); Heading("Nothing found"); Note(message) } } }
@Composable fun Notice(text: String) { Surface(color=Color(0xFFFFF5DE), shape=Design.radius) { Row(Modifier.fillMaxWidth().padding(12.dp),horizontalArrangement=Arrangement.spacedBy(8.dp)) { Icon(Icons.Rounded.Info,null,tint=Color(0xFF805000),modifier=Modifier.size(20.dp)); Text(text, Modifier.weight(1f),style=MaterialTheme.typography.bodySmall,color=Color(0xFF684A17)) } } }
@Composable fun ScreenBody(content: @Composable ColumnScope.() -> Unit) { Box(Modifier.fillMaxSize().background(Design.canvasGradient), contentAlignment=Alignment.TopCenter) { Column(Modifier.widthIn(max=600.dp).fillMaxWidth().verticalScroll(rememberScrollState()).padding(Design.space), verticalArrangement=Arrangement.spacedBy(Design.space), content=content) } }
@Composable fun Confirm(message: String, cancel: ()->Unit, confirm: ()->Unit) { AlertDialog(onDismissRequest=cancel, title={Text("Confirm action")}, text={Text(message)}, confirmButton={TextButton(onClick=confirm){Text("Confirm",color=Design.error)}}, dismissButton={TextButton(onClick=cancel){Text("Cancel")}}) }

// Place a lawfully obtained Jameel Noori Nastaleeq font in assets/fonts/ to activate it.
// No font binary is included in this source distribution.
@Composable fun UrduText(value: String, color: Color = Design.green, size: Int = 20) {
    val context = LocalContext.current
    val family = remember(context) {
        val file = listOf("fonts/noori_nastaleeq_regular.ttf", "fonts/jameel_noori_nastaleeq.ttf", "fonts/noto_nastaliq_urdu_regular.ttf").firstOrNull { path -> runCatching { context.assets.open(path).use { true } }.getOrDefault(false) }
        if (file != null) runCatching { android.graphics.Typeface.createFromAsset(context.assets,file); FontFamily(Font(path=file, assetManager=context.assets, weight=FontWeight.Normal)) }.getOrDefault(FontFamily.Serif) else FontFamily.Serif
    }
    Text(value, modifier=Modifier.fillMaxWidth().padding(vertical=3.dp), style=TextStyle(fontFamily=family,fontWeight=FontWeight.Normal,fontSynthesis=FontSynthesis.None,fontSize=size.sp,lineHeight=(size*2.1f).sp,textDirection=TextDirection.Rtl,platformStyle=PlatformTextStyle(includeFontPadding=true)),color=color)
}
@Composable fun IconTile(image: ImageVector, modifier: Modifier = Modifier) {
    Box(modifier.size(42.dp).clip(Design.radius).background(Design.pale),contentAlignment=Alignment.Center) { Icon(image,null,tint=Design.forest,modifier=Modifier.size(23.dp)) }
}
@Composable fun Intro(urdu:String) {
    Column(verticalArrangement=Arrangement.spacedBy(4.dp)) {
        UrduText(urdu,size=22)
    }
}
@Composable fun HomeHero() {
    Box(Modifier.fillMaxWidth().clip(Design.heroRadius).background(Design.greenGradient)) {
        Box(Modifier.align(Alignment.TopEnd).offset(x=46.dp,y=(-38).dp).size(170.dp).border(1.dp,Color.White.copy(alpha=.16f),CircleShape).padding(18.dp).border(1.dp,Color.White.copy(alpha=.12f),CircleShape))
        Column(Modifier.padding(18.dp),verticalArrangement=Arrangement.spacedBy(4.dp)) {
            Text("Healthy crops, better harvests.",fontSize=25.sp,lineHeight=31.sp,fontWeight=FontWeight.Bold,color=Color.White)
            UrduText("صحت مند فصل، بہتر پیداوار",Color(0xFFFFE6A9),23)
        }
    }
}
@Composable fun SamplePhoto(image:Int,description:String,caption:String,modifier:Modifier=Modifier) {
    Box(modifier.clip(Design.radius)) {
        Photo(image,description,Modifier.matchParentSize())
        Row(Modifier.align(Alignment.BottomStart).padding(8.dp).clip(Design.radius).background(Design.forest.copy(alpha=.9f)).padding(horizontal=9.dp,vertical=6.dp),verticalAlignment=Alignment.CenterVertically,horizontalArrangement=Arrangement.spacedBy(5.dp)) { Icon(Icons.Rounded.PhotoCamera,null,tint=Color.White,modifier=Modifier.size(15.dp));Text(caption,color=Color.White,fontSize=11.sp) }
    }
}
@Composable fun Step(number:Int,text:String) { Row(horizontalArrangement=Arrangement.spacedBy(10.dp),verticalAlignment=Alignment.CenterVertically) { Box(Modifier.size(28.dp).clip(Design.radius).background(Design.pale),contentAlignment=Alignment.Center){Text("$number",color=Design.forest,fontWeight=FontWeight.Bold)};Text(text,Modifier.weight(1f),style=MaterialTheme.typography.bodyMedium) } }
@Composable fun SettingHeading(icon:ImageVector,title:String,body:String?=null) { Row(verticalAlignment=Alignment.CenterVertically,horizontalArrangement=Arrangement.spacedBy(10.dp)) { IconTile(icon); Column(Modifier.weight(1f)) { Heading(title); if(body!=null) Note(body) } } }

@Composable fun AdaptivePair(first: @Composable (Modifier) -> Unit, second: @Composable (Modifier) -> Unit) {
    BoxWithConstraints(Modifier.fillMaxWidth()) {
        val scale = LocalDensity.current.fontScale
        if (maxWidth.value / scale < 320f) {
            Column(verticalArrangement=Arrangement.spacedBy(8.dp)) { first(Modifier.fillMaxWidth()); second(Modifier.fillMaxWidth()) }
        } else {
            Row(horizontalArrangement=Arrangement.spacedBy(8.dp), verticalAlignment=Alignment.Top) { first(Modifier.weight(1f)); second(Modifier.weight(1f)) }
        }
    }
}
