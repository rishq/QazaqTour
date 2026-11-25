package androidx.fragment.app;

import android.util.Log;
import ch.qos.logback.core.CoreConstants;
import defpackage.bl20;
import defpackage.ll20;
import defpackage.ywd;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class z extends bl20 {
    public static final ywd i = new ywd((byte) 0);
    public final boolean f;
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public final HashMap e = new HashMap();
    public boolean g = false;
    public boolean h = false;

    public z(boolean z) {
        this.f = z;
    }

    @Override // defpackage.bl20
    public final void A6() {
        if (y.P(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.g = true;
    }

    public final void B6(Fragment fragment) {
        if (this.h) {
            if (y.P(2)) {
                Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
                return;
            }
            return;
        }
        String str = fragment.mWho;
        HashMap map = this.c;
        if (map.containsKey(str)) {
            return;
        }
        map.put(fragment.mWho, fragment);
        if (y.P(2)) {
            Log.v("FragmentManager", "Updating retained Fragments: Added " + fragment);
        }
    }

    public final void C6(Fragment fragment, boolean z) {
        if (y.P(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + fragment);
        }
        E6(fragment.mWho, z);
    }

    public final void D6(String str, boolean z) {
        if (y.P(3)) {
            Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
        }
        E6(str, z);
    }

    public final void E6(String str, boolean z) {
        HashMap map = this.d;
        z zVar = (z) map.get(str);
        if (zVar != null) {
            if (z) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(zVar.d.keySet());
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    zVar.D6((String) it.next(), true);
                }
            }
            zVar.A6();
            map.remove(str);
        }
        HashMap map2 = this.e;
        ll20 ll20Var = (ll20) map2.get(str);
        if (ll20Var != null) {
            ll20Var.a();
            map2.remove(str);
        }
    }

    public final void F6(Fragment fragment) {
        if (this.h) {
            if (y.P(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.c.remove(fragment.mWho) == null || !y.P(2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + fragment);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || z.class != obj.getClass()) {
            return false;
        }
        z zVar = (z) obj;
        return this.c.equals(zVar.c) && this.d.equals(zVar.d) && this.e.equals(zVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + (this.c.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator it2 = this.d.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator it3 = this.e.keySet().iterator();
        while (it3.hasNext()) {
            sb.append((String) it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(CoreConstants.RIGHT_PARENTHESIS_CHAR);
        return sb.toString();
    }
}
