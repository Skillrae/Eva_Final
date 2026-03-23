package com.example.evafinal.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.SearchView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.evafinal.R
import com.example.evafinal.databinding.FragmentListaBinding
import com.example.evafinal.ui.adapters.VideojuegoAdapter
import com.example.evafinal.ui.viewmodel.VideojuegoViewModel

class ListaFragment : Fragment() {

    private var binding: FragmentListaBinding? = null

    private val viewModel: VideojuegoViewModel by viewModels()
    private lateinit var adapter: VideojuegoAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentListaBinding.inflate(inflater, container, false)
        return binding?.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = VideojuegoAdapter { id ->
            val bundle = Bundle()
            bundle.putInt("videojuegoId", id)
            findNavController().navigate(R.id.action_listaFragment_to_detalleFragment, bundle)
        }

        binding?.rvVideojuegos?.layoutManager = LinearLayoutManager(requireContext())
        binding?.rvVideojuegos?.adapter = adapter

        binding?.searchView?.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                viewModel.buscar(query ?: "")
                return true
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                viewModel.buscar(newText ?: "")
                return true
            }
        })

        viewModel.todosLosVideojuegos.observe(viewLifecycleOwner) { lista ->
            adapter.submitList(lista)
        }

        binding?.fabContacto?.setOnClickListener {
            findNavController().navigate(R.id.action_listaFragment_to_formularioFragment)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        binding = null
    }
}