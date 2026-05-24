
package br.com.gamevault

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import br.com.gamevault.databinding.ActivityMainBinding
import br.com.gamevault.model.Game
import br.com.gamevault.ui.adapter.GameAdapter
import br.com.gamevault.viewmodel.GameViewModel
import android.content.Intent

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val viewModel: GameViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)

        val adapter = GameAdapter(

            onDeleteClick = {

                viewModel.delete(it)
            },

            onItemClick = { game ->

                val intent =
                    Intent(this, DetailActivity::class.java)

                intent.putExtra("title", game.title)

                intent.putExtra(
                    "description",
                    game.description
                )

                intent.putExtra(
                    "category",
                    game.category
                )

                startActivity(intent)
            }
        )

        binding.recyclerGames.layoutManager =
            LinearLayoutManager(this)

        binding.recyclerGames.adapter = adapter

        viewModel.allGames.observe(this) {

            adapter.setData(it)
        }

        binding.btnAdd.setOnClickListener {

            val title =
                binding.edtTitle.text.toString()

            val description =
                binding.edtDescription.text.toString()

            val category =
                binding.edtCategory.text.toString()

            if (
                title.isNotEmpty() &&
                description.isNotEmpty()
            ) {

                val game = Game(
                    title = title,
                    description = description,
                    category = category,
                    imageUrl = ""
                )

                viewModel.insert(game)

                binding.edtTitle.text.clear()
                binding.edtDescription.text.clear()
                binding.edtCategory.text.clear()
            }
        }
    }
}
