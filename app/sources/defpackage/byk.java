package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class byk extends aij {
    public final vyv b;
    public final gb4 c;
    public final axk d;

    public byk(vyv vyvVar, gb4 gb4Var, axk axkVar) {
        gb4Var.getClass();
        axkVar.getClass();
        this.b = vyvVar;
        this.c = gb4Var;
        this.d = axkVar;
    }

    @Override // defpackage.aij
    public final sy0 L(cyk cykVar) {
        ys0 ys0Var;
        ad0 ad0VarD = mri.D(this.d);
        ws0 ws0Var = this.b.d;
        gb4 gb4Var = this.c;
        if (gb4Var instanceof cb4) {
            ys0Var = ys0.ActivityPolyline;
        } else if (gb4Var instanceof eb4) {
            ys0Var = ys0.ActivityStats;
        } else if (gb4Var instanceof wa4) {
            ys0Var = ys0.ActivityPolylineAndStats;
        } else if (gb4Var instanceof ab4) {
            ys0Var = ys0.PetAvatarStats;
        } else if (gb4Var instanceof za4) {
            ys0Var = ys0.Recap;
        } else if (gb4Var instanceof bb4) {
            ys0Var = ys0.activityPhotoAndStats;
        } else if (Intrinsics.f(gb4Var, ya4.a)) {
            ys0Var = ys0.ActivityFallStats;
        } else if (gb4Var instanceof xa4) {
            ys0Var = ys0.ActivityElevationGraph;
        } else if (gb4Var instanceof fb4) {
            ys0Var = ys0.TrailActivityCard;
        } else {
            if (!(gb4Var instanceof db4)) {
                k530.a();
                return null;
            }
            ys0Var = ys0.ActivitySplits;
        }
        return new z1w(ad0VarD, ws0Var, ys0Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof byk)) {
            return false;
        }
        byk bykVar = (byk) obj;
        return this.b.equals(bykVar.b) && Intrinsics.f(this.c, bykVar.c) && this.d == bykVar.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SharingOptionTapped(shareTarget=" + this.b + ", assetType=" + this.c + ", shareLayout=" + this.d + ")";
    }
}
