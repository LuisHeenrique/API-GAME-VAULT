package br.com.gamevault.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import br.com.gamevault.R
import br.com.gamevault.databinding.ItemGameBinding
import br.com.gamevault.model.Game

class GameAdapter(
    private val onDeleteClick: (Game) -> Unit,
    private val onItemClick: (Game) -> Unit
) : RecyclerView.Adapter<GameAdapter.GameViewHolder>() {

    private var gameList = emptyList<Game>()

    inner class GameViewHolder(
        val binding: ItemGameBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): GameViewHolder {

        val binding = ItemGameBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return GameViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: GameViewHolder,
        position: Int
    ) {

        val currentGame = gameList[position]

        holder.binding.txtTitle.text =
            currentGame.title

        holder.binding.txtDescription.text =
            currentGame.description

        holder.binding.txtCategory.text =
            currentGame.category
        when (currentGame.title.lowercase()) {

            "gta v" -> {
                holder.binding.imgGame.setImageResource(
                    R.drawable.gtav
                )
            }

            "cs2" -> {
                holder.binding.imgGame.setImageResource(
                    R.drawable.counterstrike2
                )
            }

            "hollow knight" -> {
                holder.binding.imgGame.setImageResource(
                    R.drawable.hollowknight
                )
            }

            "league of legends" -> {
                holder.binding.imgGame.setImageResource(
                    R.drawable.leagueoflegends
                )
            }

            "street fighter 5" -> {
                holder.binding.imgGame.setImageResource(
                    R.drawable.streetfighter5
                )
            }

            "ea fc 26" -> {
                holder.binding.imgGame.setImageResource(
                    R.drawable.eafc25
                )
            }

            else -> {
                holder.binding.imgGame.setImageResource(
                    R.drawable.ic_launcher_foreground
                )
            }
        }

        holder.binding.btnDelete.setOnClickListener {
            onDeleteClick(currentGame)
        }

        holder.itemView.setOnClickListener {

            onItemClick(currentGame)
        }
    }

    override fun getItemCount(): Int {
        return gameList.size
    }

    fun setData(games: List<Game>) {
        gameList = games
        notifyDataSetChanged()
    }
}