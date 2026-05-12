package com.catolog.app.ui.feed

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.catolog.app.data.model.Comment
import com.catolog.app.data.model.FeedPost
import com.catolog.app.data.repository.FeedRepository
import com.catolog.app.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FeedViewModel @Inject constructor(
    private val repo: FeedRepository
) : ViewModel() {

    private val _feed = MutableLiveData<Resource<List<FeedPost>>>()
    val feed: LiveData<Resource<List<FeedPost>>> = _feed

    private val _postDetail = MutableLiveData<Resource<FeedPost>>()
    val postDetail: LiveData<Resource<FeedPost>> = _postDetail

    private val _comments = MutableLiveData<Resource<List<Comment>>>()
    val comments: LiveData<Resource<List<Comment>>> = _comments

    fun loadFeed() {
        viewModelScope.launch {
            _feed.value = Resource.Loading
            _feed.value = repo.getFeed()
        }
    }

    fun loadPostDetail(id: Long) {
        viewModelScope.launch {
            _postDetail.value = Resource.Loading
            _postDetail.value = repo.getPostDetail(id)
        }
    }

    fun loadComments(postId: Long) {
        viewModelScope.launch {
            _comments.value = Resource.Loading
            _comments.value = repo.getComments(postId)
        }
    }

    fun toggleLike(postId: Long, isLiked: Boolean) {
        viewModelScope.launch { repo.toggleLike(postId, isLiked) }
    }
}
