package com.example.todoapp.ui.main.adapter

import android.content.Context
import android.graphics.Paint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.example.todoapp.R
import com.example.todoapp.data.local.model.Todd

class ToddAdapter(
    private val context: Context,
    private val ToddList: ArrayList<Todd>,
    private val onDeleteClick: (Todd) -> Unit
) : RecyclerView.Adapter<ToddAdapter.CardTaasarimiNesneTutuci>() {

    inner class CardTaasarimiNesneTutuci(view: View) : RecyclerView.ViewHolder(view) {
        val cbDone: CheckBox = view.findViewById(R.id.cbDone)
        val ivDelete: ImageView = view.findViewById(R.id.ivDelete)
        val tvTaskTitle: TextView = view.findViewById(R.id.tvTaskTitle)
        val tvDate: TextView = view.findViewById(R.id.tvDate)
        val tvCategory: TextView = view.findViewById(R.id.tvCategory)
        val tvPriority: TextView = view.findViewById(R.id.tvPriority)
        val cardCategory: CardView = view.findViewById(R.id.cardCategory)
        val cardPriority: CardView = view.findViewById(R.id.cardPriority)
    }

    override fun getItemCount(): Int = ToddList.size

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CardTaasarimiNesneTutuci {
        val tasarim = LayoutInflater.from(context)
            .inflate(R.layout.todd_card, parent, false)
        return CardTaasarimiNesneTutuci(tasarim)
    }

    override fun onBindViewHolder(holder: CardTaasarimiNesneTutuci, position: Int) {
        val todd = ToddList[position]

        // 🔤 TEMEL VERİLER
        holder.tvTaskTitle.text = todd.todd_name
        holder.tvDate.text = todd.todd_date
        holder.tvCategory.text = todd.todd_category

        // Category
        when (todd.todd_category) {
            "Okul" -> holder.cardCategory.setCardBackgroundColor(0xFF2563EB.toInt())
            "İş" -> holder.cardCategory.setCardBackgroundColor(0xFF059669.toInt())
            "Kişisel" -> holder.cardCategory.setCardBackgroundColor(0xFF7C3AED.toInt())
            else -> holder.cardCategory.setCardBackgroundColor(0xFF6B7280.toInt())
        }
        //Privot
        when (todd.todd_priority) {
            1 -> {
                holder.tvPriority.text = "Düşük"
                holder.cardPriority.setCardBackgroundColor(0xFF16A34A.toInt())
            }
            2 -> {
                holder.tvPriority.text = "Orta"
                holder.cardPriority.setCardBackgroundColor(0xFFD97706.toInt())
            }
            3 -> {
                holder.tvPriority.text = "Yüksek"
                holder.cardPriority.setCardBackgroundColor(0xFFDC2626.toInt())
            }
        }

        // Delete
        holder.ivDelete.setOnClickListener {
            onDeleteClick(todd)
        }

        // ☑️ CHECKBOX
        holder.cbDone.setOnCheckedChangeListener(null)
        holder.cbDone.isChecked = false

        holder.cbDone.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                holder.tvTaskTitle.paintFlags =
                    holder.tvTaskTitle.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
            } else {
                holder.tvTaskTitle.paintFlags =
                    holder.tvTaskTitle.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
            }
        }
    }
}
