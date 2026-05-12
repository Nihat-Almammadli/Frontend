package com.catolog.app.data.model;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0005H\u00c6\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0012JN\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010!\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\"\u001a\u00020\u0007H\u00d6\u0001R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u001a\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\r\u00a8\u0006#"}, d2 = {"Lcom/catolog/app/data/model/PhotoSubmitResponse;", "", "stepIndex", "", "passed", "", "reason", "", "attemptsLeft", "missionCompleted", "pointsEarned", "(IZLjava/lang/String;IZLjava/lang/Integer;)V", "getAttemptsLeft", "()I", "getMissionCompleted", "()Z", "getPassed", "getPointsEarned", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getReason", "()Ljava/lang/String;", "getStepIndex", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(IZLjava/lang/String;IZLjava/lang/Integer;)Lcom/catolog/app/data/model/PhotoSubmitResponse;", "equals", "other", "hashCode", "toString", "app_debug"})
public final class PhotoSubmitResponse {
    @com.google.gson.annotations.SerializedName(value = "step_index")
    private final int stepIndex = 0;
    private final boolean passed = false;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String reason = null;
    @com.google.gson.annotations.SerializedName(value = "attempts_left")
    private final int attemptsLeft = 0;
    @com.google.gson.annotations.SerializedName(value = "mission_completed")
    private final boolean missionCompleted = false;
    @com.google.gson.annotations.SerializedName(value = "points_earned")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Integer pointsEarned = null;
    
    public PhotoSubmitResponse(int stepIndex, boolean passed, @org.jetbrains.annotations.Nullable()
    java.lang.String reason, int attemptsLeft, boolean missionCompleted, @org.jetbrains.annotations.Nullable()
    java.lang.Integer pointsEarned) {
        super();
    }
    
    public final int getStepIndex() {
        return 0;
    }
    
    public final boolean getPassed() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getReason() {
        return null;
    }
    
    public final int getAttemptsLeft() {
        return 0;
    }
    
    public final boolean getMissionCompleted() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer getPointsEarned() {
        return null;
    }
    
    public final int component1() {
        return 0;
    }
    
    public final boolean component2() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component3() {
        return null;
    }
    
    public final int component4() {
        return 0;
    }
    
    public final boolean component5() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer component6() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.catolog.app.data.model.PhotoSubmitResponse copy(int stepIndex, boolean passed, @org.jetbrains.annotations.Nullable()
    java.lang.String reason, int attemptsLeft, boolean missionCompleted, @org.jetbrains.annotations.Nullable()
    java.lang.Integer pointsEarned) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}