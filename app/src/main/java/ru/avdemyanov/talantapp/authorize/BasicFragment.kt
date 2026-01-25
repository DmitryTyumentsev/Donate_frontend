package ru.avdemyanov.talantapp.authorize

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import ru.avdemyanov.talantapp.R
import ru.avdemyanov.talantapp.databinding.FragmentBasicBinding


class BasicFragment : Fragment() {

    private var param1: String? = null
    private var param2: String? = null
    private var _binding: FragmentBasicBinding? = null
    private val binding get() = _binding!!



    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentBasicBinding.inflate(inflater)

        // Inflate the layout for this fragment
        return binding.root
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}