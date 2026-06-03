/*
 * Copyright (C) 2023 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.example.lunchtray.datasource

import com.example.lunchtray.model.MenuItem.AccompanimentItem
import com.example.lunchtray.model.MenuItem.EntreeItem
import com.example.lunchtray.model.MenuItem.SideDishItem

/**
 * Список доступных блюд для экранов меню.
 */
object DataSource {

    val entreeMenuItems = listOf(
        EntreeItem(
            name = "Запеченная цветная капуста",
            description = "Цветная капуста в специях, запеченная до золотистой корочки",
            price = 420.00,
        ),
        EntreeItem(
            name = "Чили с тремя видами фасоли",
            description = "Черная, красная и белая фасоль, томленная с овощами и луком",
            price = 360.00,
        ),
        EntreeItem(
            name = "Паста с грибами",
            description = "Пенне с шампиньонами, базиликом, томатами, чесноком и оливковым маслом",
            price = 470.00,
        ),
        EntreeItem(
            name = "Овощная сковорода с фасолью",
            description = "Сезонные овощи, черная фасоль, фирменные специи, авокадо и маринованный лук",
            price = 490.00,
        )
    )

    val sideDishMenuItems = listOf(
        SideDishItem(
            name = "Летний салат",
            description = "Томаты, листья салата, персик, авокадо и бальзамическая заправка",
            price = 230.00,
        ),
        SideDishItem(
            name = "Тыквенный суп",
            description = "Печеная тыква, сладкий перец и ароматное масло с чили",
            price = 260.00,
        ),
        SideDishItem(
            name = "Пряный картофель",
            description = "Молодой картофель, обжаренный с домашней смесью специй",
            price = 210.00,
        ),
        SideDishItem(
            name = "Кокосовый рис",
            description = "Рис с кокосовым молоком, лаймом и легкой сладостью",
            price = 180.00,
        )
    )

    val accompanimentMenuItems = listOf(
        AccompanimentItem(
            name = "Булочка к обеду",
            description = "Свежая пшеничная булочка собственной выпечки",
            price = 70.00,
        ),
        AccompanimentItem(
            name = "Ягодный микс",
            description = "Клубника, черника, малина и голубика",
            price = 150.00,
        ),
        AccompanimentItem(
            name = "Маринованные овощи",
            description = "Огурцы и морковь в пряном маринаде",
            price = 90.00,
        )
    )
}
