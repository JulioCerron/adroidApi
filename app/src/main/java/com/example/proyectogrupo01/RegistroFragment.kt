package com.example.proyectogrupo01

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.proyectogrupo01.databinding.ActivityMainBinding
import com.example.proyectogrupo01.databinding.FragmentCatalogoBinding
import com.example.proyectogrupo01.databinding.FragmentRegistroBinding

class RegistroFragment : Fragment() {
    private var _binding: FragmentRegistroBinding? = null

    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?

    ): View? {
        _binding= FragmentRegistroBinding.inflate(inflater,container ,false)
        return binding.root
    }

}