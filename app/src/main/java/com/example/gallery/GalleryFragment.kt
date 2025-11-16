package com.example.gallery

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.view.ActionMode
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class GalleryFragment : Fragment() {

    private var actionMode: ActionMode? = null
    private var selectedPos: Int = -1

    private lateinit var adapter: GalleryAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_gallery, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerView: RecyclerView = view.findViewById(R.id.recyclerViewGallery)

        recyclerView.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)

        val images = listOf(
            R.drawable.image1,
            R.drawable.image2,
            R.drawable.image3,
            R.drawable.image4,
            R.drawable.image5,
            R.drawable.image6,
            R.drawable.image7,
            R.drawable.image8,
            R.drawable.image9
        )
        adapter = GalleryAdapter(images)

        // 🔥 Aquí conectamos el onLongClick del adapter
        adapter.onLongClick = { view, position ->

            if (actionMode == null) {
                selectedPos = position
                view.isSelected = true

                // Iniciar ActionMode
                actionMode = (activity as? AppCompatActivity)?.startSupportActionMode(actionModeCallback)
            }
        }
        recyclerView.adapter = adapter
    }

    private val actionModeCallback = object : ActionMode.Callback {

        override fun onCreateActionMode(mode: ActionMode, menu: Menu): Boolean {
            mode.menuInflater.inflate(R.menu.context_menu_gallery, menu)
            return true
        }

        override fun onPrepareActionMode(mode: ActionMode, menu: Menu): Boolean = false

        override fun onActionItemClicked(mode: ActionMode, item: MenuItem): Boolean {

            when (item.itemId) {

                R.id.action_editar -> {
                    Toast.makeText(
                        requireContext(),
                        "Editar imagen $selectedPos",
                        Toast.LENGTH_SHORT
                    ).show()
                }

                R.id.action_eliminar -> {
                    Toast.makeText(
                        requireContext(),
                        "Eliminar imagen $selectedPos",
                        Toast.LENGTH_SHORT
                    ).show()
                }

                R.id.action_compartir -> {
                    Toast.makeText(
                        requireContext(),
                        "Compartir imagen $selectedPos",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }

            mode.finish()
            return true
        }

        override fun onDestroyActionMode(mode: ActionMode) {
            actionMode = null
            selectedPos = -1
        }
    }
}