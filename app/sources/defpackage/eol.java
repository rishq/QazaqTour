package defpackage;

import android.os.Bundle;
import androidx.navigation.fragment.NavHostFragment;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class eol implements equ {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ eol(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.equ
    public final Bundle a() {
        Pair[] pairArr;
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                Bundle bundleG = ((dol) obj).g();
                if (bundleG != null) {
                    return bundleG;
                }
                Bundle bundle = Bundle.EMPTY;
                bundle.getClass();
                return bundle;
            case 1:
                int i = ((NavHostFragment) obj).d;
                if (i != 0) {
                    return ut3.X(new Pair("android-support-nav:fragment:graphId", Integer.valueOf(i)));
                }
                Bundle bundle2 = Bundle.EMPTY;
                bundle2.getClass();
                return bundle2;
            default:
                zt9 zt9Var = (zt9) obj;
                for (Map.Entry entry : sjk.m((LinkedHashMap) zt9Var.f).entrySet()) {
                    zt9Var.P(((e6x) ((vhl) entry.getValue())).getValue(), (String) entry.getKey());
                }
                for (Map.Entry entry2 : sjk.m((LinkedHashMap) zt9Var.d).entrySet()) {
                    zt9Var.P(((equ) entry2.getValue()).a(), (String) entry2.getKey());
                }
                LinkedHashMap linkedHashMap = (LinkedHashMap) zt9Var.c;
                if (linkedHashMap.isEmpty()) {
                    pairArr = new Pair[0];
                } else {
                    ArrayList arrayList = new ArrayList(linkedHashMap.size());
                    for (Map.Entry entry3 : linkedHashMap.entrySet()) {
                        arrayList.add(new Pair((String) entry3.getKey(), entry3.getValue()));
                    }
                    pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
                }
                return ut3.X((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        }
    }
}
