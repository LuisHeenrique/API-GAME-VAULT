package br.com.gamevault

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import br.com.gamevault.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        binding =
            ActivityDetailBinding.inflate(layoutInflater)

        setContentView(binding.root)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val title =
            intent.getStringExtra("title")

        val description =
            intent.getStringExtra("description")

        val category =
            intent.getStringExtra("category")

        binding.txtTitle.text = title

        binding.txtDescription.text = description

        binding.txtCategory.text = category

        when (title?.lowercase()) {

            "gta v" -> {
                binding.imgGame.setImageResource(
                    R.drawable.gtav
                )
            }

            "cs2" -> {
                binding.imgGame.setImageResource(
                    R.drawable.counterstrike2
                )
            }

            "hollow knight" -> {
                binding.imgGame.setImageResource(
                    R.drawable.hollowknight
                )
            }

            "league of legends" -> {
                binding.imgGame.setImageResource(
                    R.drawable.leagueoflegends
                )
            }

            "street fighter 5" -> {
                binding.imgGame.setImageResource(
                    R.drawable.streetfighter5
                )
            }

            "ea fc 25" -> {
                binding.imgGame.setImageResource(
                    R.drawable.eafc25
                )
            }
            else -> {
                binding.imgGame.setImageResource(
                    R.drawable.ic_launcher_foreground
                )
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {

        finish()

        return true
    }
}
