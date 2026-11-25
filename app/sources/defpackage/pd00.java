package defpackage;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public class pd00 extends a63 implements Serializable {
    public static final pd00 NONE = new pd00();
    private static final long serialVersionUID = 1;
    private boolean isMarkedForDeletion;
    private boolean isMarkedForSync;

    @iuj
    private long trailLocalId;

    @SerializedName("trailId")
    private long trailRemoteId;
    private int uploadAttemptCount;
    private wq10 user;

    public pd00(long j, long j2, String str, wq10 wq10Var) {
        super(j, new i2l(str, null, null, null, null));
        this.isMarkedForDeletion = false;
        this.isMarkedForSync = false;
        this.trailRemoteId = j2;
        this.user = wq10Var;
    }

    @Override // defpackage.a63
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj) || getClass() != obj.getClass()) {
            return false;
        }
        pd00 pd00Var = (pd00) obj;
        return this.trailLocalId == pd00Var.trailLocalId && this.trailRemoteId == pd00Var.trailRemoteId;
    }

    public long getTrailLocalId() {
        return this.trailLocalId;
    }

    public long getTrailRemoteId() {
        return this.trailRemoteId;
    }

    public int getUploadAttemptCount() {
        return this.uploadAttemptCount;
    }

    public wq10 getUser() {
        return this.user;
    }

    @Override // defpackage.a63
    public int hashCode() {
        int iHashCode = super.hashCode() * 31;
        long j = this.trailLocalId;
        return ((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (this.trailRemoteId ^ (this.trailRemoteId >>> 32)));
    }

    public boolean isMarkedForDeletion() {
        return this.isMarkedForDeletion;
    }

    public boolean isMarkedForSync() {
        return this.isMarkedForSync;
    }

    public void setMarkedForDeletion(boolean z) {
        this.isMarkedForDeletion = z;
    }

    public void setMarkedForSync(boolean z) {
        this.isMarkedForSync = z;
    }

    public void setTrailLocalId(long j) {
        this.trailLocalId = j;
    }

    public void setTrailRemoteId(long j) {
        this.trailRemoteId = j;
    }

    public void setUploadAttemptCount(int i) {
        this.uploadAttemptCount = i;
    }

    public void setUser(wq10 wq10Var) {
        this.user = wq10Var;
    }

    @Override // defpackage.a63
    public String toString() {
        StringBuilder sb = new StringBuilder("TrailPhoto [trailLocalId=");
        sb.append(this.trailLocalId);
        sb.append(", trailRemoteId=");
        sb.append(this.trailRemoteId);
        sb.append(", user=");
        sb.append(this.user);
        sb.append(", uploadAttemptCount=");
        sb.append(this.uploadAttemptCount);
        sb.append(", toString()=");
        return u.p(sb, super.toString(), "]");
    }

    public pd00() {
        this.isMarkedForDeletion = false;
        this.isMarkedForSync = false;
        this.user = new wq10();
    }

    public pd00(long j, long j2, String str, String str2, int i, k8j k8jVar, String str3, i2l i2lVar, long j3, long j4, wq10 wq10Var) {
        super(j, j2, str, str2, i, k8jVar, str3, i2lVar);
        this.isMarkedForDeletion = false;
        this.isMarkedForSync = false;
        this.trailLocalId = j3;
        this.trailRemoteId = j4;
        this.user = wq10Var;
    }
}
