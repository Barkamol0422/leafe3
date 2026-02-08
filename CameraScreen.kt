package com.example.plantdisease

import android.annotation.SuppressLint
import androidx.camera.core.*
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.runtime.*
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import java.io.File

@SuppressLint("UnsafeOptInUsageError")
@Composable
fun CameraScreen(
    useRearCamera: Boolean,
    onImageCaptured: (String) -> Unit,
    onClose: () -> Unit
) {

    val context = LocalContext.current
    val previewView = remember { PreviewView(context) }

    var lensFacing by remember {
        mutableStateOf(
            if (useRearCamera)
                CameraSelector.LENS_FACING_BACK
            else
                CameraSelector.LENS_FACING_FRONT
        )
    }

    Box {

        AndroidView(
            factory = { previewView },
            modifier = Modifier.fillMaxSize()
        )

        Row(
            modifier = Modifier.padding(20.dp)
        ) {

            Button(onClick = {

                lensFacing =
                    if (lensFacing == CameraSelector.LENS_FACING_BACK)
                        CameraSelector.LENS_FACING_FRONT
                    else
                        CameraSelector.LENS_FACING_BACK

            }) {
                Text("🔄")
            }

            Spacer(modifier = Modifier.width(10.dp))

            Button(onClick = {
                onClose()
            }) {
                Text("❌")
            }
        }
    }

    LaunchedEffect(lensFacing) {

        val cameraProvider =
            ProcessCameraProvider.getInstance(context).get()

        val preview = Preview.Builder().build().also {
            it.setSurfaceProvider(previewView.surfaceProvider)
        }

        val cameraSelector =
            CameraSelector.Builder()
                .requireLensFacing(lensFacing)
                .build()

        cameraProvider.unbindAll()

        cameraProvider.bindToLifecycle(
            context as androidx.lifecycle.LifecycleOwner,
            cameraSelector,
            preview
        )
    }
}
