package com.example.hw_3_1

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.hw_3_1.databinding.ItemAnimalBinding

class AnimalAdapter(
    val animalList: List<AnimalModel>,
    private val onclick: (AnimalModel) -> Unit
) :
    RecyclerView.Adapter<AnimalAdapter.AnimalViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): AnimalViewHolder {
        return AnimalViewHolder(
            ItemAnimalBinding.inflate(
                LayoutInflater.from(parent.context),
                parent, false


            )

        )
    }

    override fun onBindViewHolder(
        holder: AnimalViewHolder,
        position: Int
    ) {
        holder.onBind(animalList[position])
    }

    override fun getItemCount(): Int {
        return animalList.size
    }

    inner class AnimalViewHolder(private val biding: ItemAnimalBinding) :
        RecyclerView.ViewHolder(biding.root) {

        fun onBind(model: AnimalModel) {
            biding.tvTitle.text = model.title
            biding.tvDesc.text = model.desc

            biding.imgAnimal.loadImg(model.img)

            biding.root.setOnClickListener {
                onclick(model)
            }
        }
    }
}
