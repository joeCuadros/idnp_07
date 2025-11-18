package com.idnp2025b.lab07

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.io.BufferedReader
import java.io.IOException
import java.io.InputStreamReader

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: EdificacionAdapter
    private lateinit var searchEditText: EditText
    private lateinit var edificacionList: MutableList<Edificacion>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inicializar vistas
        recyclerView = findViewById(R.id.recyclerView)
        searchEditText = findViewById(R.id.searchEditText)

        // Configurar RecyclerView
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.setHasFixedSize(true)

        // Cargar datos
        edificacionList = loadEdificaciones()

        // Configurar adapter
        adapter = EdificacionAdapter(edificacionList)
        recyclerView.adapter = adapter

        // Configurar filtro en tiempo real
        searchEditText.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                adapter.filter(s.toString())
            }

            override fun afterTextChanged(s: Editable?) {}
        })
    }

    // Método para cargar edificaciones desde archivo de texto o datos estáticos
    private fun loadEdificaciones(): MutableList<Edificacion> {
        val list = mutableListOf<Edificacion>()

        // Intentar cargar desde archivo assets
        try {
            val inputStream = assets.open("edificaciones.txt")
            val reader = BufferedReader(InputStreamReader(inputStream))

            reader.useLines { lines ->
                lines.forEach { line ->
                    val parts = line.split("|")
                    if (parts.size == 3) {
                        list.add(
                            Edificacion(
                                titulo = parts[0].trim(),
                                categoria = parts[1].trim(),
                                descripcion = parts[2].trim(),
                                imagenResId = android.R.drawable.ic_menu_gallery
                            )
                        )
                    }
                }
            }
        } catch (e: IOException) {
            // Si no existe el archivo, usar datos de ejemplo
            list.apply {
                add(
                    Edificacion(
                        "Catedral de Arequipa",
                        "Iglesia",
                        "Principal iglesia de la ciudad, construida en sillar blanco. Ubicada en la Plaza de Armas.",
                        android.R.drawable.ic_menu_gallery
                    )
                )

                add(
                    Edificacion(
                        "Monasterio de Santa Catalina",
                        "Convento",
                        "Ciudadela religiosa del siglo XVI. Uno de los monumentos más importantes de la ciudad.",
                        android.R.drawable.ic_menu_gallery
                    )
                )

                add(
                    Edificacion(
                        "Iglesia de la Compañía",
                        "Iglesia",
                        "Templo jesuita con fachada barroca mestiza. Construida en el siglo XVII.",
                        android.R.drawable.ic_menu_gallery
                    )
                )

                add(
                    Edificacion(
                        "Casa del Moral",
                        "Mansión",
                        "Casona colonial del siglo XVIII. Museo con arte y muebles de época.",
                        android.R.drawable.ic_menu_gallery
                    )
                )

                add(
                    Edificacion(
                        "Molino de Sabandía",
                        "Molino",
                        "Molino de piedra del siglo XVIII restaurado. Rodeado de paisajes andinos.",
                        android.R.drawable.ic_menu_gallery
                    )
                )

                add(
                    Edificacion(
                        "Plaza de Armas",
                        "Plaza",
                        "Centro histórico de la ciudad. Rodeada de portales de sillar y la catedral.",
                        android.R.drawable.ic_menu_gallery
                    )
                )

                add(
                    Edificacion(
                        "Mirador de Yanahuara",
                        "Mirador",
                        "Mirador con arcos de sillar y vista panorámica del volcán Misti.",
                        android.R.drawable.ic_menu_gallery
                    )
                )

                add(
                    Edificacion(
                        "Barrio de San Lázaro",
                        "Barrio histórico",
                        "Barrio más antiguo de Arequipa con calles empedradas y arquitectura colonial.",
                        android.R.drawable.ic_menu_gallery
                    )
                )
            }
        }

        return list
    }
}