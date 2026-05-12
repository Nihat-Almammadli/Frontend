package com.catolog.app.data.repository;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u001a\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006H\u0086@\u00a2\u0006\u0002\u0010\tJ\u001a\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006H\u0086@\u00a2\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2 = {"Lcom/catolog/app/data/repository/LeaderboardRepository;", "", "api", "Lcom/catolog/app/data/remote/ApiService;", "(Lcom/catolog/app/data/remote/ApiService;)V", "getAllTimeLeaderboard", "Lcom/catolog/app/util/Resource;", "", "Lcom/catolog/app/data/model/LeaderboardEntry;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMonthlyLeaderboard", "app_debug"})
public final class LeaderboardRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.catolog.app.data.remote.ApiService api = null;
    
    @javax.inject.Inject()
    public LeaderboardRepository(@org.jetbrains.annotations.NotNull()
    com.catolog.app.data.remote.ApiService api) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getMonthlyLeaderboard(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.catolog.app.util.Resource<? extends java.util.List<com.catolog.app.data.model.LeaderboardEntry>>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getAllTimeLeaderboard(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.catolog.app.util.Resource<? extends java.util.List<com.catolog.app.data.model.LeaderboardEntry>>> $completion) {
        return null;
    }
}