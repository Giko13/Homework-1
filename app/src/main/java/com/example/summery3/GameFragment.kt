package com.summery3
import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.navArgs
import com.summery3.databinding.FragmentGameBinding
import com.summery3.models.GameState
import com.summery3.models.Player
import com.summery3.viewmodels.GameViewModel
import com.summery3.viewmodels.GameViewModelFactory

class GameFragment : Fragment(R.layout.fragment_game) {
    private val args: GameFragmentArgs by navArgs()
    private lateinit var viewModel: GameViewModel
    private var binding: FragmentGameBinding? = null
    private val buttons = mutableMapOf<Pair<Int, Int>, ImageButton>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val factory = GameViewModelFactory(args.boardSize)
        viewModel = ViewModelProvider(this, factory)[GameViewModel::class.java]
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding = FragmentGameBinding.bind(view)
        createBoard()
        observeViewModel()
    }

    private fun createBoard() {
        val boardContainer = binding?.boardContainer ?: return
        val size = args.boardSize
        for (row in 0 until size) {
            val rowLayout = LinearLayout(requireContext()).apply {
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    0,
                    1.0f
                )
                orientation = LinearLayout.HORIZONTAL
            }
            for (col in 0 until size) {
                val button = ImageButton(requireContext()).apply {
                    id = View.generateViewId()
                    layoutParams = LinearLayout.LayoutParams(
                        0,
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        1.0f
                    ).apply {
                        setMargins(8, 8, 8, 8)
                    }
                    scaleType = ImageView.ScaleType.FIT_CENTER
                    setBackgroundColor(androidx.core.content.ContextCompat.getColor(requireContext(), R.color.teal_200))
                    setImageResource(android.R.color.transparent)

                    setOnClickListener {
                        viewModel.handleCellClick(row, col)
                    }
                }
                buttons[Pair(row, col)] = button
                rowLayout.addView(button)
            }
            boardContainer.addView(rowLayout)
        }
    }
    private fun observeViewModel() {
        viewModel.boardState.observe(viewLifecycleOwner) { (row, col, player) ->
            updateCell(row, col, player)
        }
        viewModel.currentPlayer.observe(viewLifecycleOwner) { player ->
            if (viewModel.gameState.value == GameState.RUNNING) {
                binding?.textViewStatus?.text = "Player ${player.symbol}'s Turn"
            }
        }
        viewModel.gameState.observe(viewLifecycleOwner) { state ->
            when (state) {
                GameState.WIN_X -> showResult("Player X Wins!")
                GameState.WIN_O -> showResult("Player O Wins!")
                GameState.DRAW -> showResult("Game Draw!")
                else -> {}
            }
        }
    }
    private fun updateCell(row: Int, col: Int, player: Player?) {
        val button = buttons[Pair(row, col)] ?: return

        val imageRes = when (player) {
            Player.PLAYER_X -> R.drawable.ic_x_symbol
            Player.PLAYER_O -> R.drawable.ic_o_symbol
            null -> android.R.color.transparent
        }
        button.setImageResource(imageRes)
        button.isEnabled = false
    }
    private fun showResult(message: String) {
        binding?.textViewStatus?.text = message
        buttons.values.forEach { it.isEnabled = false }
    }
    override fun onDestroyView() {
        super.onDestroyView()
        binding = null
    }
}