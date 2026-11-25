package com.alltrails.alltrails.ui.list.bottomsheet;

import android.os.Parcel;
import android.os.Parcelable;
import com.alltrails.alltrails.R;
import com.alltrails.denali.compose.dialog.ComposeHostDialogFragment;
import defpackage.bpy;
import defpackage.f120;
import defpackage.f2i;
import defpackage.f6s;
import defpackage.fji;
import defpackage.gh5;
import defpackage.gji;
import defpackage.l220;
import defpackage.myh;
import defpackage.qk5;
import defpackage.rk5;
import defpackage.ss4;
import defpackage.szr;
import defpackage.u7r;
import defpackage.wce;
import defpackage.x120;
import defpackage.x25;
import defpackage.xvh;
import defpackage.y;
import defpackage.y5i;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/alltrails/alltrails/ui/list/bottomsheet/ListItemIncompatiblePrivacyLevelDialog;", "Lcom/alltrails/denali/compose/dialog/ComposeHostDialogFragment;", "<init>", "()V", "ParceledListInfo", "com/alltrails/alltrails/ui/list/bottomsheet/a", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ListItemIncompatiblePrivacyLevelDialog extends ComposeHostDialogFragment {
    public static final a u = new a();
    public Function1 s = new y5i((byte) 3);
    public final xvh t = myh.a(f2i.NONE, new fji(this, 0));

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alltrails/alltrails/ui/list/bottomsheet/ListItemIncompatiblePrivacyLevelDialog$ParceledListInfo;", "Landroid/os/Parcelable;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class ParceledListInfo implements Parcelable {
        public static final Parcelable.Creator<ParceledListInfo> CREATOR = new a();
        public final long b;
        public final f120 c;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        public static final class a implements Parcelable.Creator<ParceledListInfo> {
            @Override // android.os.Parcelable.Creator
            public final ParceledListInfo createFromParcel(Parcel parcel) {
                parcel.getClass();
                long j = parcel.readLong();
                long j2 = parcel.readLong();
                long j3 = parcel.readLong();
                x120 x120Var = (x120) x120.getEntries().get(parcel.readInt());
                Serializable serializable = parcel.readSerializable();
                serializable.getClass();
                return new ParceledListInfo(j, new f120(j2, j3, x120Var, (com.alltrails.alltrails.community.service.privacy.a) serializable));
            }

            @Override // android.os.Parcelable.Creator
            public final ParceledListInfo[] newArray(int i) {
                return new ParceledListInfo[i];
            }
        }

        public ParceledListInfo(long j, f120 f120Var) {
            f120Var.getClass();
            this.b = j;
            this.c = f120Var;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ParceledListInfo)) {
                return false;
            }
            ParceledListInfo parceledListInfo = (ParceledListInfo) obj;
            return l220.b(this.b, parceledListInfo.b) && Intrinsics.f(this.c, parceledListInfo.c);
        }

        public final int hashCode() {
            return this.c.hashCode() + (Long.hashCode(this.b) * 31);
        }

        public final String toString() {
            return "ParceledListInfo(listId=" + l220.d(this.b) + ", userListItem=" + this.c + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.getClass();
            parcel.writeLong(this.b);
            f120 f120Var = this.c;
            parcel.writeLong(f120Var.a);
            parcel.writeLong(f120Var.b);
            parcel.writeInt(f120Var.c.ordinal());
            parcel.writeSerializable(f120Var.d);
        }
    }

    @Override // com.alltrails.denali.compose.dialog.ComposeHostDialogFragment
    public final void d0(rk5 rk5Var, int i) {
        u7r level;
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1212443836);
        int i3 = (wceVar.j(this) ? 4 : 2) | i;
        boolean z = false;
        byte b = 1;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            xvh xvhVar = this.t;
            x120 x120Var = ((ParceledListInfo) xvhVar.getValue()).c.c;
            com.alltrails.alltrails.community.service.privacy.a aVar = ((ParceledListInfo) xvhVar.getValue()).c.d;
            com.alltrails.alltrails.community.service.privacy.a.c cVar = aVar instanceof com.alltrails.alltrails.community.service.privacy.a.c ? (com.alltrails.alltrails.community.service.privacy.a.c) aVar : null;
            if (cVar == null || (level = cVar.getLevel()) == null) {
                level = u7r.PUBLIC;
            }
            x120 x120Var2 = x120.Map;
            if (x120Var == x120Var2 && level == u7r.FOLLOWERS_ONLY) {
                i2 = R.string.save_to_list_incompatible_privacy_level_map_followers_only_description;
            } else if (x120Var == x120Var2 && level == u7r.ONLY_ME) {
                i2 = R.string.save_to_list_incompatible_privacy_level_map_only_me_description;
            } else {
                x120 x120Var3 = x120.Recording;
                if (x120Var == x120Var3 && level == u7r.FOLLOWERS_ONLY) {
                    i2 = R.string.save_to_list_incompatible_privacy_level_activity_followers_only_description;
                } else if (x120Var == x120Var3 && level == u7r.ONLY_ME) {
                    i2 = R.string.save_to_list_incompatible_privacy_level_activity_only_me_description;
                } else {
                    y.h("ListItemIncompatiblePrivacyLevelDialogFragment", "Unexpected list item type or privacy level! List item type: " + ((ParceledListInfo) xvhVar.getValue()).c.c);
                    i2 = R.string.empty;
                }
            }
            ss4 ss4Var = ss4.i;
            bpy bpyVar = new bpy(R.string.save_to_list_incompatible_privacy_level_dialog_title);
            bpy bpyVar2 = new bpy(i2);
            gh5 gh5VarK = szr.K(788316605, wceVar, new x25((byte) 5, i2, z));
            gh5 gh5VarK2 = szr.K(1587891134, wceVar, new gji(this));
            boolean zJ = wceVar.j(this);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new fji(this, b);
                wceVar.R0(objO0);
            }
            ss4Var.e(bpyVar, null, bpyVar2, gh5VarK, gh5VarK2, null, null, (Function0) objO0, null, null, wceVar, 27648, 0, 866);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gji(this, i);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.s = new y5i((byte) 4);
    }
}
