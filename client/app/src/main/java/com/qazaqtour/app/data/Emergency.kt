package com.qazaqtour.app.data

data class EmergencyContact(val emoji: String, val title: String, val number: String)

val EMERGENCY_CONTACTS = listOf(
    EmergencyContact("🚨", "Единая служба спасения", "112"),
    EmergencyContact("🚒", "Пожарная служба", "101"),
    EmergencyContact("🚓", "Полиция", "102"),
    EmergencyContact("🚑", "Скорая помощь", "103"),
)

val VISIT_RULES = listOf(
    "Не оставляйте мусор — заберите его с собой.",
    "Разводите огонь только в разрешённых местах; в нацпарках костры часто запрещены.",
    "Не срывайте растения, не подходите близко к диким животным.",
    "Сообщите близким маршрут и время возвращения.",
    "Зарядите телефон и сохраните офлайн-карту заранее.",
    "В горах погода меняется быстро — берите тёплую одежду и воду.",
)
