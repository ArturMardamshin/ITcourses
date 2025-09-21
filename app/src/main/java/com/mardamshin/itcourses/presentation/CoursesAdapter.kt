package com.mardamshin.itcourses.presentation

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.mardamshin.itcourses.R
import com.mardamshin.itcourses.domain.pojo.CourseInfo
import okhttp3.internal.format

class CoursesAdapter(
    private val onLikeClicked: (CourseInfo) -> Unit,
    private val onNextClick: (CourseInfo) -> Unit
) : ListAdapter<CourseInfo, CoursesAdapter.VH>(DIFF) {

    companion object {
        private val DIFF = object : DiffUtil.ItemCallback<CourseInfo>() {
            override fun areItemsTheSame(oldItem: CourseInfo, newItem: CourseInfo) = oldItem.id == newItem.id
            override fun areContentsTheSame(oldItem: CourseInfo, newItem: CourseInfo) = oldItem == newItem
        }
    }

    inner class VH(view: View) : RecyclerView.ViewHolder(view) {
        private val tvTitle = view.findViewById<TextView>(R.id.tv_title)
        private val tvText = view.findViewById<TextView>(R.id.tv_text)
        private val tvRateChip = view.findViewById<TextView>(R.id.tv_rateChip)
        private val tvDateChip = view.findViewById<TextView>(R.id.tv_dateChip)
        private val tvPrice = view.findViewById<TextView>(R.id.tv_price)
        private val btnBookmark = view.findViewById<ImageButton>(R.id.btn_bookmark)
        private val tvNext = view.findViewById<TextView>(R.id.tv_next)
        private val imgPoster = view.findViewById<ImageView>(R.id.ivPoster)

        fun bind(item: CourseInfo) {
            tvTitle.text = item.title
            tvText.text = item.text
            tvRateChip.text = item.rate
            tvDateChip.text = item.startDate
            tvPrice.text = format("${item.price} ₽")

            btnBookmark.setImageResource(
                if (item.hasLike) R.drawable.ic_bookmark_filled
                else R.drawable.ic_favorite_border
            )
            btnBookmark.setOnClickListener { onLikeClicked(item) }
            tvNext.setOnClickListener { onNextClick(item) }

            val imageRes = when (item.id) {
                100 -> R.drawable.java_course
                101 -> R.drawable.cover_3d
                102 -> R.drawable.cover_python
                103 -> R.drawable.cover_system_analitic
                104 -> R.drawable.cover_analitic
                else -> throw RuntimeException("Unknown item.id")
            }
            imgPoster.setImageResource(imageRes)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_course, parent, false)
        return VH(view)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        holder.bind(getItem(position))
    }
}
