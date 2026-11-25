package defpackage;

import com.google.android.gms.internal.ads.zzbxr;
import java.util.HashSet;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class b840 implements sl60 {
    public final /* synthetic */ byte a;
    public final mxt b;

    public /* synthetic */ b840(mxt mxtVar, byte b) {
        this.a = b;
        this.b = mxtVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x006a  */
    @Override // defpackage.wl60
    public final Object g() {
        j840 j840Var;
        byte b = this.a;
        mxt mxtVar = this.b;
        switch (b) {
            case 0:
                switch ((String) mxtVar.b) {
                    case "NATIVE":
                        j840Var = j840.AD_LOADER;
                        break;
                    case "INTERSTITIAL":
                        j840Var = j840.INTERSTITIAL;
                        break;
                    case "REWARDED":
                        j840Var = j840.REWARD_BASED_VIDEO_AD;
                        break;
                    case "BANNER":
                        j840Var = j840.BANNER;
                        break;
                    default:
                        j840Var = j840.AD_INITIATER_UNSPECIFIED;
                        break;
                }
                av50.b(j840Var);
                return j840Var;
            case 1:
                String lowerCase = ((String) mxtVar.b).toLowerCase(Locale.ROOT);
                av50.b(lowerCase);
                return lowerCase;
            case 2:
                HashSet hashSet = new HashSet();
                hashSet.add(((String) mxtVar.b).toLowerCase(Locale.ROOT));
                return hashSet;
            case 3:
                return (String) mxtVar.c;
            default:
                return (zzbxr) mxtVar.d;
        }
    }
}
