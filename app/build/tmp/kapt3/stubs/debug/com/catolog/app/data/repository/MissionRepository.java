package com.catolog.app.data.repository;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010\nJ\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00062\u0006\u0010\b\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010\nJ2\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000e0\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0086@\u00a2\u0006\u0002\u0010\u0012J,\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u00062\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0086@\u00a2\u0006\u0002\u0010\u001aR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"}, d2 = {"Lcom/catolog/app/data/repository/MissionRepository;", "", "api", "Lcom/catolog/app/data/remote/ApiService;", "(Lcom/catolog/app/data/remote/ApiService;)V", "claimMission", "Lcom/catolog/app/util/Resource;", "Lcom/catolog/app/data/model/ClaimMissionResponse;", "id", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMissionDetail", "Lcom/catolog/app/data/model/Mission;", "getMissions", "", "lat", "", "lng", "(Ljava/lang/Double;Ljava/lang/Double;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "submitStepPhoto", "Lcom/catolog/app/data/model/PhotoSubmitResponse;", "missionId", "stepIndex", "", "photo", "Lokhttp3/MultipartBody$Part;", "(JILokhttp3/MultipartBody$Part;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class MissionRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.catolog.app.data.remote.ApiService api = null;
    
    @javax.inject.Inject()
    public MissionRepository(@org.jetbrains.annotations.NotNull()
    com.catolog.app.data.remote.ApiService api) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getMissions(@org.jetbrains.annotations.Nullable()
    java.lang.Double lat, @org.jetbrains.annotations.Nullable()
    java.lang.Double lng, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.catolog.app.util.Resource<? extends java.util.List<com.catolog.app.data.model.Mission>>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getMissionDetail(long id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.catolog.app.util.Resource<com.catolog.app.data.model.Mission>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object claimMission(long id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.catolog.app.util.Resource<com.catolog.app.data.model.ClaimMissionResponse>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object submitStepPhoto(long missionId, int stepIndex, @org.jetbrains.annotations.NotNull()
    okhttp3.MultipartBody.Part photo, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.catolog.app.util.Resource<com.catolog.app.data.model.PhotoSubmitResponse>> $completion) {
        return null;
    }
}