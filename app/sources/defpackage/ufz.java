package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class ufz implements Serializable {
    long activityId;
    int difficulty;
    double duration;
    long localId;
    double rating;
    int seasonEnd;
    int seasonStart;
    long trailId;
    int visitorUsage;

    public ufz(long j, long j2, long j3, double d, double d2, int i, int i2, int i3, int i4) {
        this.localId = j;
        this.activityId = j2;
        this.trailId = j3;
        this.duration = d;
        this.rating = d2;
        this.difficulty = i;
        this.visitorUsage = i2;
        this.seasonStart = i3;
        this.seasonEnd = i4;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ufz ufzVar = (ufz) obj;
        return this.activityId == ufzVar.activityId && this.difficulty == ufzVar.difficulty && Double.doubleToLongBits(this.duration) == Double.doubleToLongBits(ufzVar.duration) && this.localId == ufzVar.localId && this.rating == ufzVar.rating && this.seasonEnd == ufzVar.seasonEnd && this.seasonStart == ufzVar.seasonStart && this.trailId == ufzVar.trailId && this.visitorUsage == ufzVar.visitorUsage;
    }

    public long getActivityId() {
        return this.activityId;
    }

    public int getDifficulty() {
        return this.difficulty;
    }

    public double getDuration() {
        return this.duration;
    }

    public long getLocalId() {
        return this.localId;
    }

    public double getRating() {
        return this.rating;
    }

    public int getSeasonEnd() {
        return this.seasonEnd;
    }

    public int getSeasonStart() {
        return this.seasonStart;
    }

    public int getVisitorUsage() {
        return this.visitorUsage;
    }

    public int hashCode() {
        long j = this.activityId;
        int i = ((((int) (j ^ (j >>> 32))) + 31) * 31) + this.difficulty;
        long jDoubleToLongBits = Double.doubleToLongBits(this.duration);
        int i2 = ((i * 31) + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31;
        long j2 = this.localId;
        int i3 = i2 + ((int) (j2 ^ (j2 >>> 32)));
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.rating);
        int i4 = ((((((i3 * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)))) * 31) + this.seasonEnd) * 31) + this.seasonStart) * 31;
        long j3 = this.trailId;
        return ((i4 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + this.visitorUsage;
    }

    public void setActivityId(long j) {
        this.activityId = j;
    }

    public void setDifficulty(int i) {
        this.difficulty = i;
    }

    public void setDuration(double d) {
        this.duration = d;
    }

    public void setLocalId(long j) {
        this.localId = j;
    }

    public void setRating(double d) {
        this.rating = d;
    }

    public void setSeasonEnd(int i) {
        this.seasonEnd = i;
    }

    public void setSeasonStart(int i) {
        this.seasonStart = i;
    }

    public void setTrailId(long j) {
        this.trailId = j;
    }

    public void setVisitorUsage(int i) {
        this.visitorUsage = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("TrailActivityStats [localId=");
        sb.append(this.localId);
        sb.append(", activityId=");
        sb.append(this.activityId);
        sb.append(", trailId=");
        sb.append(this.trailId);
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(", rating=");
        sb.append(this.rating);
        sb.append(", difficulty=");
        sb.append(this.difficulty);
        sb.append(", visitorUsage=");
        sb.append(this.visitorUsage);
        sb.append(", seasonStart=");
        sb.append(this.seasonStart);
        sb.append(", seasonEnd=");
        return d6e.q(sb, "]", this.seasonEnd);
    }

    public ufz() {
    }
}
