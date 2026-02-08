@Composable
fun UltraPlantApp() {

    val viewModel: PlantViewModel = viewModel()

    Box(
        modifier = Modifier.fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFF0F2027), Color(0xFF203A43))
                )
            )
    ) {

        Column {

            CameraPreview(viewModel)

            ResultPanel(viewModel)
        }
    }
}