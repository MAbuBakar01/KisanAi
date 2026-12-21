package com.kisanai.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.background
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.rounded.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState); window.statusBarColor = android.graphics.Color.WHITE; window.navigationBarColor = android.graphics.Color.WHITE; window.decorView.systemUiVisibility = android.view.View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR or android.view.View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR; setContent { KisanTheme { KisanApp() } } }
}
data class Tab(val route:String,val name:String,val filled:ImageVector,val outline:ImageVector)
private val tabs = listOf(Tab("home","Home",Icons.Rounded.Home,Icons.Outlined.Home),Tab("history","History",Icons.Rounded.History,Icons.Outlined.History),Tab("community","Community",Icons.Rounded.Forum,Icons.Outlined.Forum),Tab("calculator","Calculator",Icons.Rounded.Calculate,Icons.Outlined.Calculate))
@OptIn(ExperimentalMaterial3Api::class)
@Composable fun KisanApp() {
    val nav = rememberNavController(); val entry by nav.currentBackStackEntryAsState(); val route = entry?.destination?.route ?: "home"
    val snack = remember { SnackbarHostState() }; val scope = rememberCoroutineScope()
    val notify: (String)->Unit = { scope.launch { snack.showSnackbar(it) }; Unit }
    val back: ()->Unit = { nav.popBackStack(); Unit }
    fun tab(target:String) { nav.navigate(target) { popUpTo(nav.graph.findStartDestination().id) {saveState=true}; launchSingleTop=true; restoreState=true } }
    val isTab = tabs.any {it.route==route}
    val title = when(route) {"home"->"KisanAI";"history"->"History";"community"->"Community Board";"calculator"->"Pesticide Calculator";"diagnosis/{id}"->"Diagnosis Result";"post/{id}"->"Post";"editor/{mode}/{id}"->if(entry?.arguments?.getString("mode")=="edit") "Edit Post" else "New Post";else->"Settings"}
    Scaffold(containerColor=Design.background, snackbarHost={SnackbarHost(snack)},
        topBar={ TopAppBar(title={if(route=="home") Row(verticalAlignment=Alignment.CenterVertically,horizontalArrangement=Arrangement.spacedBy(10.dp)) { Box(Modifier.size(42.dp).clip(Design.radius).background(Design.greenGradient),contentAlignment=Alignment.Center) { Icon(Icons.Rounded.Spa,null,tint=Color.White,modifier=Modifier.size(26.dp)) };Column { Text(title,fontWeight=FontWeight.Bold,fontSize=22.sp) } } else Text(title,fontWeight=FontWeight.Bold,maxLines=2,overflow=androidx.compose.ui.text.style.TextOverflow.Ellipsis)}, colors=TopAppBarDefaults.topAppBarColors(containerColor=Color.White,titleContentColor=Design.forest,navigationIconContentColor=Design.forest,actionIconContentColor=Design.forest),
            navigationIcon={if(!isTab) IconButton(onClick=back){Icon(Icons.Rounded.ArrowBack,"Back")}},
            actions={if(route=="home") IconButton(onClick={nav.navigate("settings")}){Icon(Icons.Rounded.Settings,"Settings")}}) },
        bottomBar={if(isTab) NavigationBar(containerColor=Color.White){ tabs.forEach { t -> NavigationBarItem(selected=route==t.route,onClick={tab(t.route)},icon={Icon(if(route==t.route)t.filled else t.outline,t.name)},label={Text(t.name,fontSize=11.sp,fontWeight=if(route==t.route) FontWeight.Bold else FontWeight.Medium)},colors=NavigationBarItemDefaults.colors(indicatorColor=Design.pale,selectedIconColor=Design.green,selectedTextColor=Design.green)) } }}
    ) { padding ->
        NavHost(navController=nav,startDestination="home",modifier=Modifier.padding(padding).fillMaxSize()) {
            composable("home") { HomeScreen(open={nav.navigate("diagnosis/$it")},notify=notify) }
            composable("history") { HistoryScreen(open={nav.navigate("diagnosis/$it")}) }
            composable("community") { CommunityScreen(open={nav.navigate("post/$it")},create={nav.navigate("editor/new/0")}) }
            composable("calculator") { CalculatorScreen() }
            composable("diagnosis/{id}",arguments=listOf(navArgument("id"){type=NavType.IntType})) { DiagnosisScreen(MockData.record(it.arguments?.getInt("id")?:1),share={nav.navigate("editor/share/${it.arguments?.getInt("id")?:1}")},deleted={tab("history")},notify=notify) }
            composable("post/{id}",arguments=listOf(navArgument("id"){type=NavType.IntType})) { PostScreen(MockData.post(it.arguments?.getInt("id")?:1),edit={nav.navigate("editor/edit/${it.arguments?.getInt("id")?:1}")},deleted={tab("community")},notify=notify) }
            composable("editor/{mode}/{id}",arguments=listOf(navArgument("mode"){type=NavType.StringType},navArgument("id"){type=NavType.IntType})) { EditorScreen(it.arguments?.getString("mode")?:"new",it.arguments?.getInt("id")?:0,back,notify) }
            composable("settings") { SettingsScreen(notify) }
        }
    }
}
