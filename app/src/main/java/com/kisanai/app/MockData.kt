package com.kisanai.app

data class Diagnosis(val id: Int, val crop: String, val disease: String, val severity: String, val date: String, val image: Int, val confidence: String)
data class Post(val id: Int, val title: String, val crop: String, val description: String, val date: String, val image: Int, val comments: List<String>)
object MockData {
    val crops = listOf("Wheat", "Rice", "Cotton", "Tomato", "Maize")
    val records = listOf(
        Diagnosis(1,"Wheat","Yellow Rust","Moderate","28 Oct 2026",R.drawable.wheat,"82%"),
        Diagnosis(2,"Rice","Blast","Severe","21 Oct 2026",R.drawable.rice,"89%"),
        Diagnosis(3,"Cotton","Leaf Curl Virus","Mild","14 Oct 2026",R.drawable.cotton,"76%"),
        Diagnosis(4,"Tomato","Early Blight","Mild","05 Oct 2026",R.drawable.tomato,"78%")
    )
    val posts = listOf(
        Post(1,"Yellow spots on wheat after rain","Wheat","Noticed orange-yellow stripes on the leaves after two days of rain. Field 3 (8 kanal).","29 Oct 2026",R.drawable.wheat,listOf("Stripes reduced after 4 days.","Will re-check on Sunday.")),
        Post(2,"Which spray worked for aphids?","Cotton","Aphids on cotton; keeping notes on the field and leaf condition.","24 Oct 2026",R.drawable.cotton,listOf("Checked the underside of leaves.")),
        Post(3,"Rice nursery turning pale","Rice","Seedlings pale after transplanting. Need to observe again.","18 Oct 2026",R.drawable.rice,emptyList())
    )
    val products = listOf("Sample fungicide", "Sample fertilizer", "Restricted sample product")
    val units = listOf("Acre", "Kanal", "Marla")
    fun record(id: Int) = records.firstOrNull { it.id == id } ?: records.first()
    fun post(id: Int) = posts.firstOrNull { it.id == id } ?: posts.first()
}
