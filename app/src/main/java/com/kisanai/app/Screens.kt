package com.kisanai.app

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@Composable fun HomeScreen(open:(Int)->Unit, notify:(String)->Unit) {
    var crop by rememberSaveable { mutableStateOf("Wheat") }; var source by rememberSaveable {mutableStateOf("Sample photo")}
    ScreenBody {
        HomeHero(); Heading("Scan your crop")
        Panel {
            SamplePhoto(MockData.records.firstOrNull{it.crop==crop}?.image?:R.drawable.wheat,"Sample crop photo",source,Modifier.fillMaxWidth().height(154.dp))
            AdaptivePair({ m -> Action("Camera",{source="Camera sample";notify("Sample photo selected")},m) }, { m -> Action("Gallery",{source="Gallery sample";notify("Sample photo selected")},m,"outline") })
            Choice("Crop (optional)",crop,MockData.crops,{crop=it})
            Action("Diagnose with AI",{val sample=MockData.records.firstOrNull{it.crop==crop};if(sample==null)notify("No sample available for $crop") else open(sample.id)},Modifier.fillMaxWidth(),"accent")
        }
        Heading("Recent diagnosis"); RecordCard(MockData.records.first(),{open(1)})
    }
}
@Composable fun RecordCard(record:Diagnosis, open:()->Unit) { Panel(Modifier.clickable(onClick=open)) { Row(verticalAlignment=Alignment.CenterVertically,horizontalArrangement=Arrangement.spacedBy(12.dp)) {
    Photo(record.image,"${record.crop} sample",Modifier.size(72.dp)); Column(Modifier.weight(1f),verticalArrangement=Arrangement.spacedBy(4.dp)) { Heading("${record.crop} · ${record.disease}"); Tag(record.severity); Note(record.date) }; Icon(Icons.Rounded.ChevronRight,null,tint=Design.green)
} } }
@Composable fun HistoryScreen(open:(Int)->Unit) {
    var query by rememberSaveable {mutableStateOf("")}; var severity by rememberSaveable {mutableStateOf("Any")}; var sort by rememberSaveable {mutableStateOf("Newest")}; var crop by rememberSaveable {mutableStateOf("All crops")}
    val filtered=MockData.records.filter{(query.isBlank() || "${it.crop} ${it.disease}".contains(query,true)) && (severity=="Any"||it.severity==severity) && (crop=="All crops"||it.crop==crop)}
    val records=when(sort){"Oldest"->filtered.reversed();"Severity"->filtered.sortedBy{listOf("Severe","Moderate","Mild").indexOf(it.severity)};else->filtered}
    ScreenBody { Intro("فصلوں کا ریکارڈ"); Field("Search crop or disease",query,{query=it}); AdaptivePair({m -> Choice("Severity",severity,listOf("Any","Mild","Moderate","Severe"),{severity=it},m)},{m -> Choice("Sort",sort,listOf("Newest","Oldest","Severity"),{sort=it},m)}); Choice("Crop",crop,listOf("All crops")+MockData.crops,{crop=it}); Note("${records.size} records"); if(records.isEmpty()) Empty("Try another search or filter.") else records.forEach{RecordCard(it,{open(it.id)})} }
}
@Composable fun DiagnosisScreen(record:Diagnosis,share:()->Unit,deleted:()->Unit,notify:(String)->Unit) {
    var crop by rememberSaveable(record.id){mutableStateOf(record.crop)}; var status by rememberSaveable(record.id){mutableStateOf("Treated")};var notes by rememberSaveable(record.id){mutableStateOf("Field 3, north side. Follow-up planned.")};var confirm by remember{mutableStateOf(false)}
    ScreenBody {
        Panel { SamplePhoto(record.image,"Crop sample","Sample diagnosis",Modifier.fillMaxWidth().height(155.dp)); Row(verticalAlignment=Alignment.CenterVertically,horizontalArrangement=Arrangement.spacedBy(8.dp)){Column(Modifier.weight(1f)){Heading(record.disease);Note("${record.crop} · ${record.date}")};Tag(record.severity)}; Surface(color=Design.pale,shape=Design.radius){Row(Modifier.fillMaxWidth().padding(12.dp),verticalAlignment=Alignment.CenterVertically,horizontalArrangement=Arrangement.spacedBy(10.dp)){Text(record.confidence,fontSize=22.sp,fontWeight=FontWeight.Bold,color=Design.forest);Column(Modifier.weight(1f),verticalArrangement=Arrangement.spacedBy(6.dp)){Note("Sample confidence");LinearProgressIndicator(progress={ (record.confidence.removeSuffix("%").toFloatOrNull()?:0f)/100f }, modifier=Modifier.fillMaxWidth(),color=Design.green,trackColor=Color.White)}}} }
        Heading("Next steps"); Panel { Step(1,"Inspect affected leaves and surrounding plants."); Step(2,"Consult a local agriculture extension officer.");Step(3,"Record changes and re-check the field.") }
        Notice("Sample diagnosis. Consult an agriculture professional.")
        Choice("Crop",crop,MockData.crops,{crop=it}); Choice("Status",status,listOf("Pending","Treated","Recovered"),{status=it}); Field("My notes",notes,{notes=it},lines=2)
        AdaptivePair({m -> Action("Save changes",{notify("Changes not saved (demo)")},m)},{m -> Action("Delete",{confirm=true},m,"danger")});Action("Share to Community",share,Modifier.fillMaxWidth(),"outline")
    };if(confirm) Confirm("Delete this sample record?",{confirm=false},{confirm=false;notify("Sample record unchanged");deleted()})
}
@Composable fun CommunityScreen(open:(Int)->Unit,create:()->Unit) {
    var query by rememberSaveable {mutableStateOf("")}; val posts=MockData.posts.filter{"${it.title} ${it.crop} ${it.description}".contains(query,true)}
    ScreenBody { Intro("کھیتوں کی ڈائری"); Field("Search posts",query,{query=it});Action("+ New post",create,Modifier.fillMaxWidth(),"accent");if(posts.isEmpty()) Empty("No matching posts.") else posts.forEach{p->Panel(Modifier.clickable{open(p.id)}){Row(horizontalArrangement=Arrangement.spacedBy(12.dp),verticalAlignment=Alignment.CenterVertically){Photo(p.image,"${p.crop} sample",Modifier.size(82.dp));Column(Modifier.weight(1f),verticalArrangement=Arrangement.spacedBy(4.dp)){Heading(p.title);Note(p.description);Tag(p.crop);Note("${p.comments.size} comments · ${p.date}")}}}} }
}
@Composable fun PostScreen(post:Post,edit:()->Unit,deleted:()->Unit,notify:(String)->Unit) {
    var comment by rememberSaveable{mutableStateOf("")};var error by rememberSaveable{mutableStateOf(false)};var confirm by remember{mutableStateOf(false)}
    ScreenBody { Panel { SettingHeading(Icons.Rounded.Spa,"My field notebook",post.date);Photo(post.image,"Post photo",Modifier.fillMaxWidth().height(156.dp));Heading(post.title);Tag(post.crop);Text(post.description) };AdaptivePair({m -> Action("Edit",edit,m,"outline")},{m -> Action("Delete",{confirm=true},m,"danger")});Heading("Comments (${post.comments.size})");if(post.comments.isEmpty()) Empty("No comments yet.") else post.comments.forEach{c->Panel{Row(verticalAlignment=Alignment.CenterVertically){IconTile(Icons.Rounded.ChatBubbleOutline);Spacer(Modifier.width(8.dp));Text(c,Modifier.weight(1f));TextButton(onClick={notify("Sample comment unchanged")},modifier=Modifier.sizeIn(minWidth=48.dp,minHeight=48.dp)){Icon(Icons.Rounded.Close,"Remove comment",tint=Design.error)}}}};Field("Add a comment",comment,{comment=it;error=false},error=if(error)"Enter a comment" else null);Action("Send",{if(comment.isBlank())error=true else {comment="";notify("Comment not saved (demo)")}},Modifier.fillMaxWidth()) }
    if(confirm) Confirm("Delete this sample post?",{confirm=false},{confirm=false;notify("Sample record unchanged");deleted()})
}
@Composable fun EditorScreen(mode:String,id:Int,back:()->Unit,notify:(String)->Unit) {
    val post=if(mode=="edit")MockData.post(id) else null; val record=if(mode=="share")MockData.record(id) else null
    var title by rememberSaveable(mode,id){mutableStateOf(post?.title?:record?.let{"${it.disease} on ${it.crop}"}?:"")};var crop by rememberSaveable(mode,id){mutableStateOf(post?.crop?:record?.crop?:"Wheat")};var description by rememberSaveable(mode,id){mutableStateOf(post?.description?:record?.let{"${it.disease}. Follow-up needed."}?:"")};var photo by rememberSaveable{mutableStateOf(post!=null||record!=null)};var validate by rememberSaveable{mutableStateOf(false)}
    ScreenBody { Intro("فصل کا مشاہدہ");Field("Title *",title,{title=it},error=if(validate&&title.isBlank())"Title is required" else null);Choice("Crop",crop,MockData.crops,{crop=it});Field("Description *",description,{description=it},error=if(validate&&description.isBlank())"Description is required" else null,lines=4);if(photo)Photo(post?.image?:record?.image?:R.drawable.wheat,"Sample attachment",Modifier.fillMaxWidth().height(125.dp));Action(if(photo)"Remove sample photo" else "Add photo (optional)",{photo=!photo},Modifier.fillMaxWidth(),"outline");AdaptivePair({m -> Action("Save post",{validate=true;if(title.isNotBlank()&&description.isNotBlank()){notify("Post not saved (demo)");back()}},m)},{m -> Action("Cancel",back,m,"outline")}) }
}
@Composable fun CalculatorScreen() {
    var product by rememberSaveable{mutableStateOf(MockData.products.first())};var size by rememberSaveable{mutableStateOf("8")};var unit by rememberSaveable{mutableStateOf("Kanal")};var crop by rememberSaveable{mutableStateOf("Wheat")};var validate by rememberSaveable{mutableStateOf(false)};var result by rememberSaveable{mutableStateOf(false)}
    val valid=size.toDoubleOrNull()?.let{it.isFinite()&&it>0}==true
    ScreenBody { Intro("زرعی حساب کتاب"); Panel { Choice("Product",product,MockData.products,{product=it;result=false});AdaptivePair({m -> OutlinedTextField(size,{size=it;result=false},label={Text("Field size")},singleLine=true,keyboardOptions=KeyboardOptions(keyboardType=KeyboardType.Decimal),isError=validate&&!valid,supportingText=if(validate&&!valid){{Text("Enter a positive size")}}else null,modifier=m)},{m -> Choice("Unit",unit,MockData.units,{unit=it;result=false},m)});Choice("Crop",crop,MockData.crops,{crop=it;result=false});Action("Calculate",{validate=true;result=valid},Modifier.fillMaxWidth()) };if(result) Panel {Heading("Result (sample data)");Note("Field input: $size $unit · $crop");if(product==MockData.products.last()){Tag("Severe");Text("Restricted sample — do not use",color=Design.error)}else{listOf("Sample conversion" to "8 kanal = 1 acre","Quantity" to "Sample only","Spray water" to "Sample only","Estimated cost" to "Rs. 1,200 (mock)","Product status" to "Not verified").forEach{(a,b)->Row(horizontalArrangement=Arrangement.spacedBy(8.dp)){Text(a,Modifier.weight(1f),style=MaterialTheme.typography.bodyMedium,color=Design.muted);Text(b,Modifier.weight(1f),textAlign=androidx.compose.ui.text.style.TextAlign.End)}}};Notice("Sample figures only. Not a dosage recommendation.") } }
}
@Composable fun SettingsScreen(notify:(String)->Unit) {
    var language by rememberSaveable{mutableStateOf("English")};var unit by rememberSaveable{mutableStateOf("Kanal")};var voice by rememberSaveable{mutableStateOf(true)};var about by remember{mutableStateOf(false)};var clear by remember{mutableStateOf(false)}
    ScreenBody { Intro("اپنی پسند کی ترتیبات"); Panel {SettingHeading(Icons.Rounded.Language,"Language");UrduText("اردو");Choice("Display language",language,listOf("English","Urdu"),{language=it;notify("Language selection is a preview")});if(language=="Urdu")UrduText("کسان اے آئی — فصلوں کی دیکھ بھال")};Panel{Row(verticalAlignment=Alignment.CenterVertically,horizontalArrangement=Arrangement.spacedBy(8.dp)){IconTile(Icons.Rounded.VolumeUp);Column(Modifier.weight(1f)){Heading("Read results aloud")};Switch(voice,{voice=it;notify("Voice unavailable in demo")})}};Panel{SettingHeading(Icons.Rounded.Straighten,"Field measurement");Choice("Default field unit",unit,MockData.units,{unit=it;notify("Preference not saved (demo)")})};Panel(Modifier.clickable{about=true}){SettingHeading(Icons.Rounded.Info,"About & disclaimer","AI advice is guidance only")};Action("Clear all saved data",{clear=true},Modifier.fillMaxWidth(),"danger");Note("Version 0.2.2") }
    if(about) AlertDialog(onDismissRequest={about=false},title={Text("About KisanAI")},text={Text("Crop-care assistant for Pakistani farmers. Sample diagnoses and product data are not treatment advice.")},confirmButton={TextButton(onClick={about=false}){Text("Close")}})
    if(clear) Confirm("Clear saved data?",{clear=false},{clear=false;notify("No saved data")})
}
