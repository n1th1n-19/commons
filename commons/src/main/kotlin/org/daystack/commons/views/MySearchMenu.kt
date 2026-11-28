package org.daystack.commons.views

import android.app.Activity
import android.content.Context
import android.util.AttributeSet
import android.content.res.Configuration
import android.view.LayoutInflater
import androidx.coordinatorlayout.widget.CoordinatorLayout
import androidx.core.view.isVisible
import com.google.android.material.appbar.AppBarLayout
import com.google.android.material.appbar.MaterialToolbar
import org.daystack.commons.R
import org.daystack.commons.activities.BaseSimpleActivity
import org.daystack.commons.databinding.MenuSearchBinding
import org.daystack.commons.extensions.adjustAlpha
import org.daystack.commons.extensions.applyColorFilter
import org.daystack.commons.extensions.getContrastColor
import org.daystack.commons.extensions.getProperBackgroundColor
import org.daystack.commons.extensions.getProperPrimaryColor
import org.daystack.commons.extensions.hideKeyboard
import org.daystack.commons.extensions.onTextChangeListener
import org.daystack.commons.extensions.removeBit
import org.daystack.commons.extensions.showKeyboard
import org.daystack.commons.helpers.LOWER_ALPHA
import org.daystack.commons.helpers.MEDIUM_ALPHA

open class MySearchMenu(context: Context, attrs: AttributeSet) : MyAppBarLayout(context, attrs) {
    var isSearchOpen = false
    var useArrowIcon = false
    var onSearchOpenListener: (() -> Unit)? = null
    var onSearchClosedListener: (() -> Unit)? = null
    var onSearchTextChangedListener: ((text: String) -> Unit)? = null
    var onNavigateBackClickListener: (() -> Unit)? = null

    val binding = MenuSearchBinding.inflate(LayoutInflater.from(context), this)

    override val toolbar: MaterialToolbar?
        get() = binding.topToolbar

    fun setupMenu() {
        binding.topToolbarSearchIcon.setOnClickListener {
            if (isSearchOpen) {
                closeSearch()
            } else if (useArrowIcon && onNavigateBackClickListener != null) {
                onNavigateBackClickListener!!()
            } else {
                binding.topToolbarSearch.requestFocus()
                (context as? Activity)?.showKeyboard(binding.topToolbarSearch)
            }
        }

        post {
            binding.topToolbarSearch.setOnFocusChangeListener { v, hasFocus ->
                if (hasFocus) {
                    openSearch()
                }
            }
        }

        binding.topToolbarSearch.onTextChangeListener { text ->
            onSearchTextChangedListener?.invoke(text)
        }
    }

    private var currentCollapse = 0

    /**
     * Shows a large title above the search field (DESIGN.md 3.1). Pass null to hide it.
     * On tall portrait screens the block keeps empty space above the title so the title and
     * search field sit in thumb range; on short or landscape screens it stays compact.
     */
    fun setLargeTitle(title: CharSequence?, subtitle: CharSequence? = null) {
        val hasTitle = !title.isNullOrEmpty()
        binding.largeTitleBlock.isVisible = hasTitle
        binding.dsLargeTitle.text = title
        binding.dsLargeSubtitle.text = subtitle
        binding.dsLargeSubtitle.isVisible = !subtitle.isNullOrEmpty()
        val dm = resources.displayMetrics
        val isTall = resources.configuration.orientation == Configuration.ORIENTATION_PORTRAIT &&
            dm.heightPixels / dm.density >= 640
        binding.largeTitleBlock.minimumHeight = if (hasTitle && isTall) (dm.heightPixels * 0.22f).toInt() else 0
        if (!hasTitle) applyCollapse(0)
    }

    /** How far the large title can collapse, in pixels. 0 when there is no large title. */
    fun collapseRange(): Int = if (binding.largeTitleBlock.isVisible) binding.largeTitleBlock.height else 0

    fun collapseOffset(): Int = currentCollapse

    /** Call with the absolute scroll offset of the list under the header. */
    fun onListScrolled(listScrollY: Int) {
        applyCollapse(listScrollY.coerceIn(0, collapseRange()))
    }

    /** Pixels the list should scroll to settle fully open (negative) or fully collapsed (positive). */
    fun snapDelta(): Int {
        val range = collapseRange()
        val offset = currentCollapse
        return when {
            offset <= 0 || offset >= range -> 0
            offset * 2 < range -> -offset
            else -> range - offset
        }
    }

    fun collapseNow() = applyCollapse(collapseRange())

    fun expandNow() = applyCollapse(0)

    private fun applyCollapse(offset: Int) {
        currentCollapse = offset
        val params = layoutParams as? CoordinatorLayout.LayoutParams ?: return
        val behavior = params.behavior as? AppBarLayout.Behavior ?: return
        behavior.topAndBottomOffset = -offset
    }

    fun focusView() {
        binding.topToolbarSearch.requestFocus()
    }

    private fun openSearch() {
        isSearchOpen = true
        collapseNow()
        onSearchOpenListener?.invoke()
        binding.topToolbarSearchIcon.setImageResource(R.drawable.ic_arrow_left_vector)
        binding.topToolbarSearchIcon.contentDescription = resources.getString(R.string.back)
    }

    fun closeSearch() {
        isSearchOpen = false
        expandNow()
        onSearchClosedListener?.invoke()
        binding.topToolbarSearch.setText("")
        if (!useArrowIcon) {
            binding.topToolbarSearchIcon.setImageResource(R.drawable.ic_search_vector)
            binding.topToolbarSearchIcon.contentDescription = resources.getString(R.string.search)
        }
        (context as? Activity)?.hideKeyboard()
    }

    fun getCurrentQuery() = binding.topToolbarSearch.text.toString()

    fun updateHintText(text: String) {
        binding.topToolbarSearch.hint = text
    }

    @Suppress("unused", "EmptyFunctionBlock")
    @Deprecated("This feature is broken for now.")
    fun toggleHideOnScroll(hideOnScroll: Boolean) {}

    fun toggleForceArrowBackIcon(useArrowBack: Boolean) {
        this.useArrowIcon = useArrowBack
        val (icon, accessibilityString) = if (useArrowBack) {
            Pair(R.drawable.ic_arrow_left_vector, R.string.back)
        } else {
            Pair(R.drawable.ic_search_vector, R.string.search)
        }

        binding.topToolbarSearchIcon.setImageResource(icon)
        binding.topToolbarSearchIcon.contentDescription = resources.getString(accessibilityString)
    }

    fun updateColors() {
        val backgroundColor = context.getProperBackgroundColor()
        val contrastColor = backgroundColor.getContrastColor()

        setBackgroundColor(backgroundColor)
        binding.topToolbarSearchIcon.applyColorFilter(contrastColor)
        binding.toolbarContainer.background?.applyColorFilter(context.getColor(R.color.ds_bg_field))
        binding.dsLargeTitle.setTextColor(contrastColor)
        binding.dsLargeSubtitle.setTextColor(contrastColor.adjustAlpha(0.8f))
        binding.topToolbarSearch.setTextColor(contrastColor)
        binding.topToolbarSearch.setHintTextColor(contrastColor.adjustAlpha(MEDIUM_ALPHA))
        (context as? BaseSimpleActivity)?.updateTopBarColors(this, backgroundColor)
    }
}
