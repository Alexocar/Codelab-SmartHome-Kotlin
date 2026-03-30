fun main() {
    val myTv = SmartTvDevice("Android TV", "Entertainment")
    val myLight = SmartLightDevice("Google Light", "Utility")
    val myHome = SmartHome(myTv, myLight)

    println("--- ESTADO INICIAL ---")
    myHome.printSmartTvInfo()
    myHome.printSmartLightInfo()

    println("\n--- ACTIVANDO SMART HOME ---")
    myHome.turnOnTv()
    myHome.turnOnLight()

    println("\n--- PROBANDO CONTROLES (DESAFÍO) ---")
    // Al llamar a estos métodos, el SmartTvDevice ejecutará sus propios println
    myHome.decreaseTvVolume()
    myHome.changeTvChannelToPrevious()
    myHome.decreaseLightBrightness()

    println("\nDispositivos activos: ${myHome.deviceTurnOnCount}")

    println("\n--- APAGANDO TODO ---")
    myHome.turnOffAllDevices()
    println("Finalizado. Dispositivos activos: ${myHome.deviceTurnOnCount}")
}