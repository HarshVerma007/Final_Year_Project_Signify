import tensorflow as tf

# Load the TFLite model
interpreter = tf.lite.Interpreter(model_path='model.tflite')
interpreter.allocate_tensors()

# Get input details
input_details = interpreter.get_input_details()
output_details = interpreter.get_output_details()

# Print input details
for detail in input_details:
    print("Input Details:")
    print(f"Name: {detail['name']}")
    print(f"Shape: {detail['shape']}")
    print(f"Dtype: {detail['dtype']}")

# Print output details
for detail in output_details:
    print("Output Details:")
    print(f"Name: {detail['name']}")
    print(f"Shape: {detail['shape']}")
    print(f"Dtype: {detail['dtype']}")
