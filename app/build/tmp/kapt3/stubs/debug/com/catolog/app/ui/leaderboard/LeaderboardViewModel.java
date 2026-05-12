package com.catolog.app.ui.leaderboard;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u0012R \u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R#\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR#\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2 = {"Lcom/catolog/app/ui/leaderboard/LeaderboardViewModel;", "Landroidx/lifecycle/ViewModel;", "repo", "Lcom/catolog/app/data/repository/LeaderboardRepository;", "(Lcom/catolog/app/data/repository/LeaderboardRepository;)V", "_allTime", "Landroidx/lifecycle/MutableLiveData;", "Lcom/catolog/app/util/Resource;", "", "Lcom/catolog/app/data/model/LeaderboardEntry;", "_monthly", "allTime", "Landroidx/lifecycle/LiveData;", "getAllTime", "()Landroidx/lifecycle/LiveData;", "monthly", "getMonthly", "loadAllTime", "", "loadMonthly", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class LeaderboardViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.catolog.app.data.repository.LeaderboardRepository repo = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.catolog.app.util.Resource<java.util.List<com.catolog.app.data.model.LeaderboardEntry>>> _monthly = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.catolog.app.util.Resource<java.util.List<com.catolog.app.data.model.LeaderboardEntry>>> monthly = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.catolog.app.util.Resource<java.util.List<com.catolog.app.data.model.LeaderboardEntry>>> _allTime = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.catolog.app.util.Resource<java.util.List<com.catolog.app.data.model.LeaderboardEntry>>> allTime = null;
    
    @javax.inject.Inject()
    public LeaderboardViewModel(@org.jetbrains.annotations.NotNull()
    com.catolog.app.data.repository.LeaderboardRepository repo) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.catolog.app.util.Resource<java.util.List<com.catolog.app.data.model.LeaderboardEntry>>> getMonthly() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.catolog.app.util.Resource<java.util.List<com.catolog.app.data.model.LeaderboardEntry>>> getAllTime() {
        return null;
    }
    
    public final void loadMonthly() {
    }
    
    public final void loadAllTime() {
    }
}