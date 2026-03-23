package com.example.evafinal.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.bumptech.glide.Glide
import com.example.evafinal.databinding.FragmentDetalleBinding
import com.example.evafinal.ui.viewmodel.VideojuegoViewModel

class DetalleFragment : Fragment() {

    private var binding: FragmentDetalleBinding? = null

    private val viewModel: VideojuegoViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentDetalleBinding.inflate(inflater, container, false)
        return binding?.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val id = arguments?.getInt("videojuegoId") ?: -1
        if (id != -1) {
            viewModel.obtenerDetalle(id).observe(viewLifecycleOwner) { videojuego ->
                if (videojuego != null) {
                    binding?.detalleNombre?.text = videojuego.nombre
                    binding?.detalleFecha?.text = "Fecha de Lanzamiento: ${videojuego.fechaLanzamiento}"
                    binding?.detalleDescripcion?.text = videojuego.descripcion
                    
                    val context = requireContext()
                    binding?.detalleImagen?.let {
                        Glide.with(context)
                            .load(videojuego.imagenUrl)
                            .into(it)
                    }
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        binding = null
    }
}