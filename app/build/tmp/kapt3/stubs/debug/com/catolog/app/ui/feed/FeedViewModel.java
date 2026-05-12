package com.catolog.app.ui.feed;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\u0016J\u000e\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u0018J\u0016\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001eR \u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\b0\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R#\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R#\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\b0\u00070\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u001d\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00070\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001f"}, d2 = {"Lcom/catolog/app/ui/feed/FeedViewModel;", "Landroidx/lifecycle/ViewModel;", "repo", "Lcom/catolog/app/data/repository/FeedRepository;", "(Lcom/catolog/app/data/repository/FeedRepository;)V", "_comments", "Landroidx/lifecycle/MutableLiveData;", "Lcom/catolog/app/util/Resource;", "", "Lcom/catolog/app/data/model/Comment;", "_feed", "Lcom/catolog/app/data/model/FeedPost;", "_postDetail", "comments", "Landroidx/lifecycle/LiveData;", "getComments", "()Landroidx/lifecycle/LiveData;", "feed", "getFeed", "postDetail", "getPostDetail", "loadComments", "", "postId", "", "loadFeed", "loadPostDetail", "id", "toggleLike", "isLiked", "", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class FeedViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.catolog.app.data.repository.FeedRepository repo = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.catolog.app.util.Resource<java.util.List<com.catolog.app.data.model.FeedPost>>> _feed = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.catolog.app.util.Resource<java.util.List<com.catolog.app.data.model.FeedPost>>> feed = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.catolog.app.util.Resource<com.catolog.app.data.model.FeedPost>> _postDetail = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.catolog.app.util.Resource<com.catolog.app.data.model.FeedPost>> postDetail = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.catolog.app.util.Resource<java.util.List<com.catolog.app.data.model.Comment>>> _comments = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.catolog.app.util.Resource<java.util.List<com.catolog.app.data.model.Comment>>> comments = null;
    
    @javax.inject.Inject()
    public FeedViewModel(@org.jetbrains.annotations.NotNull()
    com.catolog.app.data.repository.FeedRepository repo) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.catolog.app.util.Resource<java.util.List<com.catolog.app.data.model.FeedPost>>> getFeed() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.catolog.app.util.Resource<com.catolog.app.data.model.FeedPost>> getPostDetail() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.catolog.app.util.Resource<java.util.List<com.catolog.app.data.model.Comment>>> getComments() {
        return null;
    }
    
    public final void loadFeed() {
    }
    
    public final void loadPostDetail(long id) {
    }
    
    public final void loadComments(long postId) {
    }
    
    public final void toggleLike(long postId, boolean isLiked) {
    }
}