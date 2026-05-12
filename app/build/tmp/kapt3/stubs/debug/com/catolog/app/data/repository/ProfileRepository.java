package com.catolog.app.data.repository;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010\nJ\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0006H\u0086@\u00a2\u0006\u0002\u0010\rJ\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u00062\u0006\u0010\b\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010\nJ\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010\nJ&\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u00062\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0086@\u00a2\u0006\u0002\u0010\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2 = {"Lcom/catolog/app/data/repository/ProfileRepository;", "", "api", "Lcom/catolog/app/data/remote/ApiService;", "(Lcom/catolog/app/data/remote/ApiService;)V", "followUser", "Lcom/catolog/app/util/Resource;", "", "userId", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMyProfile", "Lcom/catolog/app/data/model/User;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserProfile", "unfollowUser", "updateProfile", "displayName", "", "photo", "Lokhttp3/MultipartBody$Part;", "(Ljava/lang/String;Lokhttp3/MultipartBody$Part;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class ProfileRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.catolog.app.data.remote.ApiService api = null;
    
    @javax.inject.Inject()
    public ProfileRepository(@org.jetbrains.annotations.NotNull()
    com.catolog.app.data.remote.ApiService api) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getMyProfile(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.catolog.app.util.Resource<com.catolog.app.data.model.User>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getUserProfile(long userId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.catolog.app.util.Resource<com.catolog.app.data.model.User>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateProfile(@org.jetbrains.annotations.NotNull()
    java.lang.String displayName, @org.jetbrains.annotations.Nullable()
    okhttp3.MultipartBody.Part photo, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.catolog.app.util.Resource<com.catolog.app.data.model.User>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object followUser(long userId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.catolog.app.util.Resource<kotlin.Unit>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object unfollowUser(long userId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.catolog.app.util.Resource<kotlin.Unit>> $completion) {
        return null;
    }
}