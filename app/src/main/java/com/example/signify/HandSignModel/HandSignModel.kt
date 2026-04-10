import android.content.Context
import android.graphics.ImageFormat
import androidx.annotation.OptIn
import androidx.camera.core.ExperimentalGetImage
import androidx.camera.core.ImageProxy
import org.tensorflow.lite.Interpreter
import java.io.FileInputStream
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.nio.channels.FileChannel

class HandSignModel(context: Context) {
    private val tflite: Interpreter

    init {
        tflite = Interpreter(loadModelFile(context))
    }

    private fun loadModelFile(context: Context): ByteBuffer {
        val assetFileDescriptor = context.assets.openFd("hand_sign_model.tflite")
        val fileInputStream = FileInputStream(assetFileDescriptor.fileDescriptor)
        val fileChannel = fileInputStream.channel
        val startOffset = assetFileDescriptor.startOffset
        val declaredLength = assetFileDescriptor.declaredLength
        return fileChannel.map(FileChannel.MapMode.READ_ONLY, startOffset, declaredLength)
    }

    // Process each frame and classify the hand sign
    fun classify(imageProxy: ImageProxy): String {
        val inputBuffer = convertImageToBuffer(imageProxy)  // Convert the image to input format
        val outputBuffer = Array(1) { FloatArray(10) }  // Output for 10 hand signs
        tflite.run(inputBuffer, outputBuffer)  // Run the model on the input frame

        // Return the hand sign detected by the model
        return getHandSign(outputBuffer[0])
    }

    @OptIn(ExperimentalGetImage::class)
    private fun convertImageToBuffer(imageProxy: ImageProxy): ByteBuffer {
        val image = imageProxy.image ?: throw IllegalStateException("ImageProxy has no image")
        if (image.format != ImageFormat.YUV_420_888) {
            throw IllegalArgumentException("Expected YUV image format")
        }

        // Allocate buffer for the image (assuming 224x224 input size and RGB)
        val buffer = ByteBuffer.allocateDirect(1 * 224 * 224 * 3)
        buffer.order(ByteOrder.nativeOrder())

        // TODO: Convert YUV to RGB and resize image to 224x224
        // This requires additional code to process the image correctly

        return buffer
    }

    // Return the corresponding hand sign based on model output
    private fun getHandSign(prediction: FloatArray): String {
        val maxIndex = prediction.indices.maxByOrNull { prediction[it] } ?: -1
        return when (maxIndex) {
            0 -> "Thumbs Up"
            1 -> "Peace Sign"
            2 -> "Okay"
            else -> "Unknown"
        }
    }
}
