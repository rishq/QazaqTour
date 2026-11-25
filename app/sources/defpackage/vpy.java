package defpackage;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\u0007\u0010\u0005¨\u0006\t"}, d2 = {"Lvpy;", "", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "background", "b", "blockquote", "QazaqTour:guides-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class vpy {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("background")
    private final String background;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("blockquote")
    private final String blockquote;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBackground() {
        return this.background;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getBlockquote() {
        return this.blockquote;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vpy)) {
            return false;
        }
        vpy vpyVar = (vpy) obj;
        return Intrinsics.f(this.background, vpyVar.background) && Intrinsics.f(this.blockquote, vpyVar.blockquote);
    }

    public final int hashCode() {
        return ((this.background == null ? 0 : this.background.hashCode()) * 31) + (this.blockquote != null ? this.blockquote.hashCode() : 0);
    }

    public final String toString() {
        return u.k("Theme(background=", this.background, ", blockquote=", this.blockquote, ")");
    }
}
