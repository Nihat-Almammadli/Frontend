package com.catolog.app.data.repository;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\"\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\u0006\u0010\t\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u000bJ$\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00070\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0086@\u00a2\u0006\u0002\u0010\u0010J\u001c\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u00062\u0006\u0010\u0012\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u000bJ$\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u00062\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0016H\u0086@\u00a2\u0006\u0002\u0010\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2 = {"Lcom/catolog/app/data/repository/FeedRepository;", "", "api", "Lcom/catolog/app/data/remote/ApiService;", "(Lcom/catolog/app/data/remote/ApiService;)V", "getComments", "Lcom/catolog/app/util/Resource;", "", "Lcom/catolog/app/data/model/Comment;", "postId", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFeed", "Lcom/catolog/app/data/model/FeedPost;", "page", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPostDetail", "id", "toggleLike", "", "isLiked", "", "(JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class FeedRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.catolog.app.data.remote.ApiService api = null;
    
    @javax.inject.Inject()
    public FeedRepository(@org.jetbrains.annotations.NotNull()
    com.catolog.app.data.remote.ApiService api) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getFeed(int page, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.catolog.app.util.Resource<? extends java.util.List<com.catolog.app.data.model.FeedPost>>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getPostDetail(long id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.catolog.app.util.Resource<com.catolog.app.data.model.FeedPost>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getComments(long postId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.catolog.app.util.Resource<? extends java.util.List<com.catolog.app.data.model.Comment>>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object toggleLike(long postId, boolean isLiked, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.catolog.app.util.Resource<kotlin.Unit>> $completion) {
        return null;
    }
}