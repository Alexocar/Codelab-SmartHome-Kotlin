import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KProperty

// 1. CLASE BASE
open class SmartDevice(val name: String, val category: String) {
    var deviceStatus = "off"
        protected set

    open val deviceType = "unknown"

    open fun turnOn() { deviceStatus = "on" }
    open fun turnOff() { deviceStatus = "off" }

    fun printDeviceInfo() {
        println("Device name: $name, category: $category, type: $deviceType")
    }
}

// 2. CLASE SMART TV (MODIFICADA CON PRINTLN)
class SmartTvDevice(deviceName: String, deviceCategory: String) :
    SmartDevice(name = deviceName, category = deviceCategory) {

    override val deviceType = "Smart TV"
    private var speakerVolume by RangeRegulator(initialValue = 2, minValue = 0, maxValue = 100)
    private var channelNumber by RangeRegulator(initialValue = 1, minValue = 0, maxValue = 200)

    fun increaseSpeakerVolume() { speakerVolume++; println("Volume increased to $speakerVolume") }

    // Método del desafío con mensaje
    fun decreaseVolume() {
        speakerVolume--
        println("Speaker volume decreased to $speakerVolume.")
    }

    fun nextChannel() { channelNumber++; println("Channel increased to $channelNumber") }

    // Método del desafío con mensaje
    fun previousChannel() {
        channelNumber--
        println("Channel number decreased to $channelNumber.")
    }

    override fun turnOn() {
        super.turnOn()
        println("$name is turned on. Volume: $speakerVolume, Channel: $channelNumber.")
    }
}

// 3. CLASE SMART LIGHT (MODIFICADA CON PRINTLN)
class SmartLightDevice(deviceName: String, deviceCategory: String) :
    SmartDevice(name = deviceName, category = deviceCategory) {

    override val deviceType = "Smart Light"
    private var brightnessLevel by RangeRegulator(initialValue = 0, minValue = 0, maxValue = 100)

    fun increaseBrightness() { brightnessLevel++; println("Brightness increased to $brightnessLevel") }

    // Método del desafío con mensaje
    fun decreaseBrightness() {
        brightnessLevel--
        println("Brightness decreased to $brightnessLevel.")
    }

    override fun turnOn() {
        super.turnOn()
        brightnessLevel = 2
        println("$name turned on. Brightness level: $brightnessLevel.")
    }
}

// 4. CLASE SMART HOME (EL CONTROLADOR)
class SmartHome(val smartTvDevice: SmartTvDevice, val smartLightDevice: SmartLightDevice) {
    var deviceTurnOnCount = 0
        private set

    fun turnOnTv() { if (smartTvDevice.deviceStatus == "off") { deviceTurnOnCount++; smartTvDevice.turnOn() } }
    fun turnOffTv() { if (smartTvDevice.deviceStatus == "on") { deviceTurnOnCount--; smartTvDevice.turnOff() } }

    // Estos métodos ahora sí mostrarán texto porque llaman a los de arriba
    fun decreaseTvVolume() { if (smartTvDevice.deviceStatus == "on") smartTvDevice.decreaseVolume() }
    fun changeTvChannelToPrevious() { if (smartTvDevice.deviceStatus == "on") smartTvDevice.previousChannel() }
    fun printSmartTvInfo() { smartTvDevice.printDeviceInfo() }

    fun turnOnLight() { if (smartLightDevice.deviceStatus == "off") { deviceTurnOnCount++; smartLightDevice.turnOn() } }
    fun turnOffLight() { if (smartLightDevice.deviceStatus == "on") { deviceTurnOnCount--; smartLightDevice.turnOff() } }

    fun decreaseLightBrightness() { if (smartLightDevice.deviceStatus == "on") smartLightDevice.decreaseBrightness() }
    fun printSmartLightInfo() { smartLightDevice.printDeviceInfo() }

    fun turnOffAllDevices() { turnOffTv(); turnOffLight() }
}

// 5. REGULADOR DE RANGOS
class RangeRegulator(initialValue: Int, private val minValue: Int, private val maxValue: Int) : ReadWriteProperty<Any?, Int> {
    var fieldData = initialValue
    override fun getValue(thisRef: Any?, property: KProperty<*>): Int = fieldData
    override fun setValue(thisRef: Any?, property: KProperty<*>, value: Int) {
        if (value in minValue..maxValue) fieldData = value
    }
}