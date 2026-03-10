import tensorflow as tf

# Load the Keras model from the HDF5 file
model = tf.keras.models.load_model('model.h5')

# Initialize the TFLiteConverter
converter = tf.lite.TFLiteConverter.from_keras_model(model)

# Convert the model
tflite_model = converter.convert()

# Save the TensorFlow Lite model
with open('model.tflite', 'wb') as f:
    f.write(tflite_model)

print("Conversion successful! The TFLite model is saved as 'model.tflite'.")
