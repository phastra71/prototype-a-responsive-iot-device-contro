data class DeviceConfig(
    val deviceId: String,
    val deviceType: String,
    val connectionType: String,
    val ipAddress: String,
    val port: Int
)

data class IoTDeviceControllerConfig(
    val devices: List<DeviceConfig>,
    val uiTheme: String,
    val screenOrientation: String,
    val fontSize: Int,
    val notificationEnabled: Boolean
)

val controllerConfig = IoTDeviceControllerConfig(
    devices = listOf(
        DeviceConfig("Dev1", "TemperatureSensor", "WiFi", "192.168.0.100", 8080),
        DeviceConfig("Dev2", "HumiditySensor", "Bluetooth", "00:11:22:33:44:55", 8081),
        DeviceConfig("Dev3", "LightSensor", "WiFi", "192.168.0.101", 8082)
    ),
    uiTheme = "DarkMode",
    screenOrientation = "Portrait",
    fontSize = 18,
    notificationEnabled = true
)

fun main() {
    // Initialize IoT device controller with configuration
    val controller = IoTDeviceController(controllerConfig)
    controller.start()
}