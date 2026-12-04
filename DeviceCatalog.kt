package com.andsjailbreak.bluetoothkawaii

data class DeviceItem(
    val name: String,
    val category: String,
    val emoji: String,
    val description: String
)

object DeviceCatalog {
    val devices = listOf(
        DeviceItem("AirPods Pro", "Apple", "🎧", "Wireless earbuds"),
        DeviceItem("AirPods Max", "Apple", "🎧", "Over-ear headphones"),
        DeviceItem("Apple Watch", "Apple", "⌚", "Smart watch"),
        DeviceItem("Beats Studio Buds", "Beats", "🎵", "Wireless earbuds"),
        DeviceItem("JBL Speaker", "JBL", "🔊", "Bluetooth speaker"),
        DeviceItem("PlayStation Controller", "Sony", "🎮", "Game controller")
    )
}
