package com.example.evafinal.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.evafinal.databinding.FragmentFormularioBinding

class FormularioFragment : Fragment() {

    private var binding: FragmentFormularioBinding? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentFormularioBinding.inflate(inflater, container, false)
        return binding?.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding?.btnEnviar?.setOnClickListener {
            val nombre = binding?.etNombre?.text.toString()
            val email = binding?.etEmail?.text.toString()
            val mensaje = binding?.etMensaje?.text.toString()

            if (nombre.isNotEmpty() && email.isNotEmpty() && mensaje.isNotEmpty()) {
                Toast.makeText(requireContext(), "¡Gracias $nombre! Tu opinion nos ayuda a mejorar.", Toast.LENGTH_LONG).show()
                findNavController().navigateUp()
            } else {
                Toast.makeText(requireContext(), "Por favor, completa los datos requeridos", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        binding = null
    }
}