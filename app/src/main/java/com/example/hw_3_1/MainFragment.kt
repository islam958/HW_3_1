package com.example.hw_3_1

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.hw_3_1.databinding.FragmentMainBinding


class MainFragment : Fragment() {

    private lateinit var binding: FragmentMainBinding
    private var list = arrayListOf<AnimalModel>()
    private lateinit var animalAdapter: AnimalAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentMainBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        loadData()
        initView()
    }

    private fun initView() {
        animalAdapter = AnimalAdapter(list) { animal ->
            val action = MainFragmentDirections
                .actionMainFragmentToMainDetailFragment()

            findNavController().navigate(action)
        }
        binding.rvAnimal.layoutManager = LinearLayoutManager(requireContext())
        binding.rvAnimal.adapter = animalAdapter
    }

    private fun loadData() {

        list = arrayListOf<AnimalModel>(
            AnimalModel(
                img = "https://media.istockphoto.com/id/1420676204/ru/%D1%84%D0%BE%D1%82%D0%BE/%D0%BF%D0%BE%D1%80%D1%82%D1%80%D0%B5%D1%82-%D0%BA%D0%BE%D1%80%D0%BE%D0%BB%D0%B5%D0%B2%D1%81%D0%BA%D0%BE%D0%B3%D0%BE-%D0%B1%D0%B5%D0%BD%D0%B3%D0%B0%D0%BB%D1%8C%D1%81%D0%BA%D0%BE%D0%B3%D0%BE-%D1%82%D0%B8%D0%B3%D1%80%D0%B0-%D0%BD%D0%B0%D0%B1%D0%BB%D1%8E%D0%B4%D0%B0%D1%8E%D1%89%D0%B5%D0%B3%D0%BE-%D0%B8-%D1%81%D0%BC%D0%BE%D1%82%D1%80%D1%8F%D1%89%D0%B5%D0%B3%D0%BE-%D0%B2-%D0%BA%D0%B0%D0%BC%D0%B5%D1%80%D1%83-%D0%BD%D0%B0%D1%86%D0%B8%D0%BE%D0%BD%D0%B0%D0%BB%D1%8C%D0%BD%D0%BE%D0%B5.jpg?s=612x612&w=0&k=20&c=vazJr9_nYW5Q-gS2j_FQIcmCS6l-4j348hdt6jYSOYs=",
                title = "tiger",
                desc = "cat"
            ),
            AnimalModel(
                img = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQbWYbFqDBGCI43tNBEMmkBIZyTHDOPsXcWoA&s",
                title = "Shark",
                desc = "fish"
            ),
            AnimalModel(
                img = "https://images.pexels.com/photos/1108099/pexels-photo-1108099.jpeg?cs=srgb&dl=pexels-chevanon-1108099.jpg&fm=jpg",
                title = "Dog",
                desc = "pet"
            ),
            AnimalModel(
                img = "https://media.istockphoto.com/id/1217649450/photo/chicken-or-hen-on-a-green-meadow.jpg?s=612x612&w=0&k=20&c=zRlZTkwoc-aWb3kI10OqlRLbiQw3R3_KUIchNVFgYgw=",
                title = "Chiken",
                desc = "cook"
            ),
            AnimalModel(
                img = "https://media.istockphoto.com/id/1420676204/ru/%D1%84%D0%BE%D1%82%D0%BE/%D0%BF%D0%BE%D1%80%D1%82%D1%80%D0%B5%D1%82-%D0%BA%D0%BE%D1%80%D0%BE%D0%BB%D0%B5%D0%B2%D1%81%D0%BA%D0%BE%D0%B3%D0%BE-%D0%B1%D0%B5%D0%BD%D0%B3%D0%B0%D0%BB%D1%8C%D1%81%D0%BA%D0%BE%D0%B3%D0%BE-%D1%82%D0%B8%D0%B3%D1%80%D0%B0-%D0%BD%D0%B0%D0%B1%D0%BB%D1%8E%D0%B4%D0%B0%D1%8E%D1%89%D0%B5%D0%B3%D0%BE-%D0%B8-%D1%81%D0%BC%D0%BE%D1%82%D1%80%D1%8F%D1%89%D0%B5%D0%B3%D0%BE-%D0%B2-%D0%BA%D0%B0%D0%BC%D0%B5%D1%80%D1%83-%D0%BD%D0%B0%D1%86%D0%B8%D0%BE%D0%BD%D0%B0%D0%BB%D1%8C%D0%BD%D0%BE%D0%B5.jpg?s=612x612&w=0&k=20&c=vazJr9_nYW5Q-gS2j_FQIcmCS6l-4j348hdt6jYSOYs=",
                title = "tiger",
                desc = "cat"
            ),
            AnimalModel(
                img = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQbWYbFqDBGCI43tNBEMmkBIZyTHDOPsXcWoA&s",
                title = "Shark",
                desc = "fish"
            ),
            AnimalModel(
                img = "https://images.pexels.com/photos/1108099/pexels-photo-1108099.jpeg?cs=srgb&dl=pexels-chevanon-1108099.jpg&fm=jpg",
                title = "Dog",
                desc = "pet"
            ),
            AnimalModel(
                img = "https://media.istockphoto.com/id/1217649450/photo/chicken-or-hen-on-a-green-meadow.jpg?s=612x612&w=0&k=20&c=zRlZTkwoc-aWb3kI10OqlRLbiQw3R3_KUIchNVFgYgw=",
                title = "Chiken",
                desc = "cook"
            ),
            AnimalModel(
                img = "https://media.istockphoto.com/id/1420676204/ru/%D1%84%D0%BE%D1%82%D0%BE/%D0%BF%D0%BE%D1%80%D1%82%D1%80%D0%B5%D1%82-%D0%BA%D0%BE%D1%80%D0%BE%D0%BB%D0%B5%D0%B2%D1%81%D0%BA%D0%BE%D0%B3%D0%BE-%D0%B1%D0%B5%D0%BD%D0%B3%D0%B0%D0%BB%D1%8C%D1%81%D0%BA%D0%BE%D0%B3%D0%BE-%D1%82%D0%B8%D0%B3%D1%80%D0%B0-%D0%BD%D0%B0%D0%B1%D0%BB%D1%8E%D0%B4%D0%B0%D1%8E%D1%89%D0%B5%D0%B3%D0%BE-%D0%B8-%D1%81%D0%BC%D0%BE%D1%82%D1%80%D1%8F%D1%89%D0%B5%D0%B3%D0%BE-%D0%B2-%D0%BA%D0%B0%D0%BC%D0%B5%D1%80%D1%83-%D0%BD%D0%B0%D1%86%D0%B8%D0%BE%D0%BD%D0%B0%D0%BB%D1%8C%D0%BD%D0%BE%D0%B5.jpg?s=612x612&w=0&k=20&c=vazJr9_nYW5Q-gS2j_FQIcmCS6l-4j348hdt6jYSOYs=",
                title = "tiger",
                desc = "cat"
            ),
            AnimalModel(
                img = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQbWYbFqDBGCI43tNBEMmkBIZyTHDOPsXcWoA&s",
                title = "Shark",
                desc = "fish"
            ),
            AnimalModel(
                img = "https://images.pexels.com/photos/1108099/pexels-photo-1108099.jpeg?cs=srgb&dl=pexels-chevanon-1108099.jpg&fm=jpg",
                title = "Dog",
                desc = "pet"
            ),
            AnimalModel(
                img = "https://media.istockphoto.com/id/1217649450/photo/chicken-or-hen-on-a-green-meadow.jpg?s=612x612&w=0&k=20&c=zRlZTkwoc-aWb3kI10OqlRLbiQw3R3_KUIchNVFgYgw=",
                title = "Chiken",
                desc = "cook"
            ),
            AnimalModel(
                img = "https://media.istockphoto.com/id/1420676204/ru/%D1%84%D0%BE%D1%82%D0%BE/%D0%BF%D0%BE%D1%80%D1%82%D1%80%D0%B5%D1%82-%D0%BA%D0%BE%D1%80%D0%BE%D0%BB%D0%B5%D0%B2%D1%81%D0%BA%D0%BE%D0%B3%D0%BE-%D0%B1%D0%B5%D0%BD%D0%B3%D0%B0%D0%BB%D1%8C%D1%81%D0%BA%D0%BE%D0%B3%D0%BE-%D1%82%D0%B8%D0%B3%D1%80%D0%B0-%D0%BD%D0%B0%D0%B1%D0%BB%D1%8E%D0%B4%D0%B0%D1%8E%D1%89%D0%B5%D0%B3%D0%BE-%D0%B8-%D1%81%D0%BC%D0%BE%D1%82%D1%80%D1%8F%D1%89%D0%B5%D0%B3%D0%BE-%D0%B2-%D0%BA%D0%B0%D0%BC%D0%B5%D1%80%D1%83-%D0%BD%D0%B0%D1%86%D0%B8%D0%BE%D0%BD%D0%B0%D0%BB%D1%8C%D0%BD%D0%BE%D0%B5.jpg?s=612x612&w=0&k=20&c=vazJr9_nYW5Q-gS2j_FQIcmCS6l-4j348hdt6jYSOYs=",
                title = "tiger",
                desc = "cat"
            ),
            AnimalModel(
                img = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQbWYbFqDBGCI43tNBEMmkBIZyTHDOPsXcWoA&s",
                title = "Shark",
                desc = "fish"
            ),
            AnimalModel(
                img = "https://images.pexels.com/photos/1108099/pexels-photo-1108099.jpeg?cs=srgb&dl=pexels-chevanon-1108099.jpg&fm=jpg",
                title = "Dog",
                desc = "pet"
            ),
            AnimalModel(
                img = "https://media.istockphoto.com/id/1217649450/photo/chicken-or-hen-on-a-green-meadow.jpg?s=612x612&w=0&k=20&c=zRlZTkwoc-aWb3kI10OqlRLbiQw3R3_KUIchNVFgYgw=",
                title = "Chiken",
                desc = "cook"
            ),
            AnimalModel(
                img = "https://media.istockphoto.com/id/1420676204/ru/%D1%84%D0%BE%D1%82%D0%BE/%D0%BF%D0%BE%D1%80%D1%82%D1%80%D0%B5%D1%82-%D0%BA%D0%BE%D1%80%D0%BE%D0%BB%D0%B5%D0%B2%D1%81%D0%BA%D0%BE%D0%B3%D0%BE-%D0%B1%D0%B5%D0%BD%D0%B3%D0%B0%D0%BB%D1%8C%D1%81%D0%BA%D0%BE%D0%B3%D0%BE-%D1%82%D0%B8%D0%B3%D1%80%D0%B0-%D0%BD%D0%B0%D0%B1%D0%BB%D1%8E%D0%B4%D0%B0%D1%8E%D1%89%D0%B5%D0%B3%D0%BE-%D0%B8-%D1%81%D0%BC%D0%BE%D1%82%D1%80%D1%8F%D1%89%D0%B5%D0%B3%D0%BE-%D0%B2-%D0%BA%D0%B0%D0%BC%D0%B5%D1%80%D1%83-%D0%BD%D0%B0%D1%86%D0%B8%D0%BE%D0%BD%D0%B0%D0%BB%D1%8C%D0%BD%D0%BE%D0%B5.jpg?s=612x612&w=0&k=20&c=vazJr9_nYW5Q-gS2j_FQIcmCS6l-4j348hdt6jYSOYs=",
                title = "tiger",
                desc = "cat"
            ),
            AnimalModel(
                img = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQbWYbFqDBGCI43tNBEMmkBIZyTHDOPsXcWoA&s",
                title = "Shark",
                desc = "fish"
            ),
            AnimalModel(
                img = "https://images.pexels.com/photos/1108099/pexels-photo-1108099.jpeg?cs=srgb&dl=pexels-chevanon-1108099.jpg&fm=jpg",
                title = "Dog",
                desc = "pet"
            ),
            AnimalModel(
                img = "https://media.istockphoto.com/id/1217649450/photo/chicken-or-hen-on-a-green-meadow.jpg?s=612x612&w=0&k=20&c=zRlZTkwoc-aWb3kI10OqlRLbiQw3R3_KUIchNVFgYgw=",
                title = "Chiken",
                desc = "cook"
            ),
            AnimalModel(
                img = "https://media.istockphoto.com/id/1420676204/ru/%D1%84%D0%BE%D1%82%D0%BE/%D0%BF%D0%BE%D1%80%D1%82%D1%80%D0%B5%D1%82-%D0%BA%D0%BE%D1%80%D0%BE%D0%BB%D0%B5%D0%B2%D1%81%D0%BA%D0%BE%D0%B3%D0%BE-%D0%B1%D0%B5%D0%BD%D0%B3%D0%B0%D0%BB%D1%8C%D1%81%D0%BA%D0%BE%D0%B3%D0%BE-%D1%82%D0%B8%D0%B3%D1%80%D0%B0-%D0%BD%D0%B0%D0%B1%D0%BB%D1%8E%D0%B4%D0%B0%D1%8E%D1%89%D0%B5%D0%B3%D0%BE-%D0%B8-%D1%81%D0%BC%D0%BE%D1%82%D1%80%D1%8F%D1%89%D0%B5%D0%B3%D0%BE-%D0%B2-%D0%BA%D0%B0%D0%BC%D0%B5%D1%80%D1%83-%D0%BD%D0%B0%D1%86%D0%B8%D0%BE%D0%BD%D0%B0%D0%BB%D1%8C%D0%BD%D0%BE%D0%B5.jpg?s=612x612&w=0&k=20&c=vazJr9_nYW5Q-gS2j_FQIcmCS6l-4j348hdt6jYSOYs=",
                title = "tiger",
                desc = "cat"
            ),
            AnimalModel(
                img = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQbWYbFqDBGCI43tNBEMmkBIZyTHDOPsXcWoA&s",
                title = "Shark",
                desc = "fish"
            ),
            AnimalModel(
                img = "https://images.pexels.com/photos/1108099/pexels-photo-1108099.jpeg?cs=srgb&dl=pexels-chevanon-1108099.jpg&fm=jpg",
                title = "Dog",
                desc = "pet"
            ),
        )
    }
}