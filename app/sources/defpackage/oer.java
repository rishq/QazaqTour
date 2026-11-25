package defpackage;

import androidx.fragment.app.Fragment;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.user.profile.photo.ProfilePhotoConfiguration;
import com.alltrails.alltrails.ui.user.profile.photo.UserProfilePhotoFragment;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class oer extends qer {
    public final long a;
    public final mb20 b;
    public final boolean c;

    public oer(long j, mb20 mb20Var, boolean z) {
        this.a = j;
        this.b = mb20Var;
        this.c = z;
    }

    @Override // defpackage.qer
    public final Fragment a() {
        u4u u4uVar = UserProfilePhotoFragment.k;
        mb20 mb20Var = this.b;
        ProfilePhotoConfiguration profilePhotoConfiguration = new ProfilePhotoConfiguration(this.a, mb20Var != null ? mb20Var.toString() : null, this.c);
        u4uVar.getClass();
        UserProfilePhotoFragment userProfilePhotoFragment = new UserProfilePhotoFragment();
        userProfilePhotoFragment.setArguments(ut3.X(new Pair("UserProfilePhotoFragment.Key.Config", profilePhotoConfiguration)));
        return userProfilePhotoFragment;
    }

    @Override // defpackage.qer
    public final int b() {
        return R.string.user_photos;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x001f  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oer)) {
            return false;
        }
        oer oerVar = (oer) obj;
        if (this.a != oerVar.a) {
            return false;
        }
        mb20 mb20Var = oerVar.b;
        mb20 mb20Var2 = this.b;
        if (mb20Var2 == null) {
            if (mb20Var == null) {
                zEquals = true;
            } else {
                zEquals = false;
            }
        } else if (mb20Var == null) {
            zEquals = false;
        } else {
            zEquals = mb20Var2.equals(mb20Var);
        }
        return zEquals && this.c == oerVar.c;
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        mb20 mb20Var = this.b;
        return Boolean.hashCode(this.c) + ((iHashCode + (mb20Var == null ? 0 : mb20Var.hashCode())) * 31);
    }

    public final String toString() {
        mb20 mb20Var = this.b;
        return coi.m(rr4.s(this.a, "Photos(userRemoteId=", ", userUuid=", mb20Var == null ? "null" : z30.a(mb20Var)), ", isFirstParty=", this.c, ")");
    }
}
