package defpackage;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class dzk implements Menu {
    public static final int[] y = {1, 4, 5, 3, 2, 0};
    public final Context a;
    public final Resources b;
    public boolean c;
    public final boolean d;
    public bzk e;
    public final ArrayList f;
    public final ArrayList g;
    public boolean h;
    public final ArrayList i;
    public final ArrayList j;
    public boolean k;
    public CharSequence m;
    public Drawable n;
    public View o;
    public ozk v;
    public boolean x;
    public boolean l = false;
    public boolean p = false;
    public boolean q = false;
    public boolean r = false;
    public boolean s = false;
    public final ArrayList t = new ArrayList();
    public final CopyOnWriteArrayList u = new CopyOnWriteArrayList();
    public boolean w = false;

    public dzk(Context context) {
        boolean z = false;
        this.a = context;
        Resources resources = context.getResources();
        this.b = resources;
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = true;
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = true;
        if (resources.getConfiguration().keyboard != 1 && c8j.h0(ViewConfiguration.get(context))) {
            z = true;
        }
        this.d = z;
    }

    public ozk a(int i, int i2, int i3, CharSequence charSequence) {
        int i4;
        int i5 = ((-65536) & i3) >> 16;
        if (i5 < 0 || i5 >= 6) {
            k530.l("order does not contain a valid category.");
            return null;
        }
        int i6 = (y[i5] << 16) | (65535 & i3);
        ozk ozkVar = new ozk(this, i, i2, i3, i6, charSequence, this.l ? 1 : 0);
        ArrayList arrayList = this.f;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((ozk) arrayList.get(size)).d <= i6) {
                i4 = size + 1;
                arrayList.add(i4, ozkVar);
                r(true);
                return ozkVar;
            }
        }
        i4 = 0;
        arrayList.add(i4, ozkVar);
        r(true);
        return ozkVar;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i) {
        return a(0, 0, 0, this.b.getString(i));
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        int i5;
        PackageManager packageManager = this.a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i4 & 1) == 0) {
            removeGroup(i);
        }
        for (int i6 = 0; i6 < size; i6++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i6);
            int i7 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i7 < 0 ? intent : intentArr[i7]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            ozk ozkVarA = a(i, i2, i3, resolveInfo.loadLabel(packageManager));
            ozkVarA.setIcon(resolveInfo.loadIcon(packageManager));
            ozkVarA.g = intent2;
            if (menuItemArr != null && (i5 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i5] = ozkVarA;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        ozk ozkVarA = a(i, i2, i3, charSequence);
        sgx sgxVar = new sgx(this.a, this, ozkVarA);
        ozkVarA.o = sgxVar;
        sgxVar.setHeaderTitle(ozkVarA.e);
        return sgxVar;
    }

    public final void b(f0l f0lVar, Context context) {
        this.u.add(new WeakReference(f0lVar));
        f0lVar.l(context, this);
        this.k = true;
    }

    public final void c(boolean z) {
        if (this.s) {
            return;
        }
        this.s = true;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.u;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            f0l f0lVar = (f0l) weakReference.get();
            if (f0lVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                f0lVar.f(this, z);
            }
        }
        this.s = false;
    }

    @Override // android.view.Menu
    public final void clear() {
        ozk ozkVar = this.v;
        if (ozkVar != null) {
            d(ozkVar);
        }
        this.f.clear();
        r(true);
    }

    public final void clearHeader() {
        this.n = null;
        this.m = null;
        this.o = null;
        r(false);
    }

    @Override // android.view.Menu
    public final void close() {
        c(true);
    }

    public boolean d(ozk ozkVar) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.u;
        boolean zD = false;
        if (!copyOnWriteArrayList.isEmpty() && this.v == ozkVar) {
            y();
            for (WeakReference weakReference : copyOnWriteArrayList) {
                f0l f0lVar = (f0l) weakReference.get();
                if (f0lVar != null) {
                    zD = f0lVar.d(ozkVar);
                    if (zD) {
                        break;
                    }
                } else {
                    copyOnWriteArrayList.remove(weakReference);
                }
            }
            x();
            if (zD) {
                this.v = null;
            }
        }
        return zD;
    }

    public boolean e(dzk dzkVar, MenuItem menuItem) {
        bzk bzkVar = this.e;
        return bzkVar != null && bzkVar.n(dzkVar, menuItem);
    }

    public final void f(Bundle bundle) {
        Parcelable parcelable;
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:presenters");
        if (sparseParcelableArray != null) {
            CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.u;
            if (copyOnWriteArrayList.isEmpty()) {
                return;
            }
            for (WeakReference weakReference : copyOnWriteArrayList) {
                f0l f0lVar = (f0l) weakReference.get();
                if (f0lVar == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    int id = f0lVar.getId();
                    if (id > 0 && (parcelable = (Parcelable) sparseParcelableArray.get(id)) != null) {
                        f0lVar.e(parcelable);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i) {
        MenuItem menuItemFindItem;
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ozk ozkVar = (ozk) arrayList.get(i2);
            if (ozkVar.a == i) {
                return ozkVar;
            }
            if (ozkVar.hasSubMenu() && (menuItemFindItem = ozkVar.o.findItem(i)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    public final void g(Bundle bundle) {
        Parcelable parcelableH;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.u;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            f0l f0lVar = (f0l) weakReference.get();
            if (f0lVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                int id = f0lVar.getId();
                if (id > 0 && (parcelableH = f0lVar.h()) != null) {
                    sparseArray.put(id, parcelableH);
                }
            }
        }
        bundle.putSparseParcelableArray("android:menu:presenters", sparseArray);
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i) {
        return (MenuItem) this.f.get(i);
    }

    public boolean h(ozk ozkVar) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.u;
        boolean zK = false;
        if (copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        y();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            f0l f0lVar = (f0l) weakReference.get();
            if (f0lVar != null) {
                zK = f0lVar.k(ozkVar);
                if (zK) {
                    break;
                }
            } else {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
        x();
        if (zK) {
            this.v = ozkVar;
        }
        return zK;
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        if (this.x) {
            return true;
        }
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((ozk) arrayList.get(i)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    public final ozk i(int i, KeyEvent keyEvent) {
        ArrayList arrayList = this.t;
        arrayList.clear();
        j(arrayList, i, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (ozk) arrayList.get(0);
        }
        boolean zP = p();
        for (int i2 = 0; i2 < size; i2++) {
            ozk ozkVar = (ozk) arrayList.get(i2);
            char c = zP ? ozkVar.j : ozkVar.h;
            char[] cArr = keyData.meta;
            if ((c == cArr[0] && (metaState & 2) == 0) || ((c == cArr[2] && (metaState & 2) != 0) || (zP && c == '\b' && i == 67))) {
                return ozkVar;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return i(i, keyEvent) != null;
    }

    public final void j(ArrayList arrayList, int i, KeyEvent keyEvent) {
        boolean zP = p();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i == 67) {
            ArrayList arrayList2 = this.f;
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                ozk ozkVar = (ozk) arrayList2.get(i2);
                if (ozkVar.hasSubMenu()) {
                    ozkVar.o.j(arrayList, i, keyEvent);
                }
                char c = zP ? ozkVar.j : ozkVar.h;
                if ((modifiers & 69647) == ((zP ? ozkVar.k : ozkVar.i) & 69647) && c != 0) {
                    char[] cArr = keyData.meta;
                    if ((c == cArr[0] || c == cArr[2] || (zP && c == '\b' && i == 67)) && ozkVar.isEnabled()) {
                        arrayList.add(ozkVar);
                    }
                }
            }
        }
    }

    public final void k() {
        ArrayList arrayListN = n();
        if (this.k) {
            CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.u;
            boolean zJ = false;
            for (WeakReference weakReference : copyOnWriteArrayList) {
                f0l f0lVar = (f0l) weakReference.get();
                if (f0lVar == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    zJ |= f0lVar.j();
                }
            }
            ArrayList arrayList = this.i;
            ArrayList arrayList2 = this.j;
            if (zJ) {
                arrayList.clear();
                arrayList2.clear();
                int size = arrayListN.size();
                for (int i = 0; i < size; i++) {
                    ozk ozkVar = (ozk) arrayListN.get(i);
                    if ((ozkVar.x & 32) == 32) {
                        arrayList.add(ozkVar);
                    } else {
                        arrayList2.add(ozkVar);
                    }
                }
            } else {
                arrayList.clear();
                arrayList2.clear();
                arrayList2.addAll(n());
            }
            this.k = false;
        }
    }

    public String l() {
        return "android:menu:actionviewstates";
    }

    public final ArrayList n() {
        boolean z = this.h;
        ArrayList arrayList = this.g;
        if (!z) {
            return arrayList;
        }
        arrayList.clear();
        ArrayList arrayList2 = this.f;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            ozk ozkVar = (ozk) arrayList2.get(i);
            if (ozkVar.isVisible()) {
                arrayList.add(ozkVar);
            }
        }
        this.h = false;
        this.k = true;
        return arrayList;
    }

    public boolean o() {
        return this.w;
    }

    public boolean p() {
        return this.c;
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i, int i2) {
        return s(findItem(i), null, i2);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        ozk ozkVarI = i(i, keyEvent);
        boolean zS = ozkVarI != null ? s(ozkVarI, null, i2) : false;
        if ((i2 & 2) != 0) {
            c(true);
        }
        return zS;
    }

    public boolean q() {
        return this.d;
    }

    public void r(boolean z) {
        if (this.p) {
            this.q = true;
            if (z) {
                this.r = true;
                return;
            }
            return;
        }
        if (z) {
            this.h = true;
            this.k = true;
        }
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.u;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        y();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            f0l f0lVar = (f0l) weakReference.get();
            if (f0lVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                f0lVar.i(z);
            }
        }
        x();
    }

    @Override // android.view.Menu
    public final void removeGroup(int i) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i3 = -1;
                break;
            } else if (((ozk) arrayList.get(i3)).b == i) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 >= 0) {
            int size2 = arrayList.size() - i3;
            while (true) {
                int i4 = i2 + 1;
                if (i2 >= size2 || ((ozk) arrayList.get(i3)).b != i) {
                    break;
                }
                if (i3 >= 0 && i3 < arrayList.size()) {
                    arrayList.remove(i3);
                }
                i2 = i4;
            }
            r(true);
        }
    }

    @Override // android.view.Menu
    public final void removeItem(int i) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            } else if (((ozk) arrayList.get(i2)).a == i) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0 || i2 >= arrayList.size()) {
            return;
        }
        arrayList.remove(i2);
        r(true);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001a  */
    /* JADX WARN: Code duplicated, block: B:32:0x004d  */
    /* JADX WARN: Code duplicated, block: B:35:0x0054  */
    /* JADX WARN: Code duplicated, block: B:37:0x005b  */
    /* JADX WARN: Code duplicated, block: B:38:0x0060  */
    /* JADX WARN: Code duplicated, block: B:45:0x0071  */
    /* JADX WARN: Code duplicated, block: B:47:0x0075  */
    /* JADX WARN: Code duplicated, block: B:50:0x007e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0090  */
    /* JADX WARN: Code duplicated, block: B:57:0x009c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x009e  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:75:0x00be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x00a6 A[SYNTHETIC] */
    public final boolean s(MenuItem menuItem, f0l f0lVar, int i) {
        sc scVar;
        boolean zExpandActionView;
        sc scVar2;
        boolean z;
        sgx sgxVar;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList;
        f0l f0lVar2;
        ozk ozkVar = (ozk) menuItem;
        boolean zC = false;
        if (ozkVar == null || !ozkVar.isEnabled()) {
            return false;
        }
        dzk dzkVar = ozkVar.n;
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = ozkVar.p;
        if ((onMenuItemClickListener == null || !onMenuItemClickListener.onMenuItemClick(ozkVar)) && !dzkVar.e(dzkVar, ozkVar)) {
            Intent intent = ozkVar.g;
            if (intent != null) {
                try {
                    dzkVar.a.startActivity(intent);
                } catch (ActivityNotFoundException e) {
                    Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e);
                    scVar = ozkVar.A;
                    if (scVar == null) {
                    }
                    zExpandActionView = false;
                    scVar2 = ozkVar.A;
                    if (scVar2 == null) {
                        z = false;
                    } else {
                        z = false;
                    }
                    if (ozkVar.e()) {
                        zExpandActionView |= ozkVar.expandActionView();
                        if (zExpandActionView) {
                            c(true);
                        }
                    } else if (ozkVar.hasSubMenu()) {
                        if ((i & 4) == 0) {
                            c(false);
                        }
                        if (!ozkVar.hasSubMenu()) {
                            sgx sgxVar2 = new sgx(this.a, this, ozkVar);
                            ozkVar.o = sgxVar2;
                            sgxVar2.setHeaderTitle(ozkVar.e);
                        }
                        sgxVar = ozkVar.o;
                        if (z) {
                            scVar2.e(sgxVar);
                        }
                        copyOnWriteArrayList = this.u;
                        if (!copyOnWriteArrayList.isEmpty()) {
                            if (f0lVar != null) {
                            }
                            for (WeakReference weakReference : copyOnWriteArrayList) {
                                f0lVar2 = (f0l) weakReference.get();
                                if (f0lVar2 == null) {
                                    copyOnWriteArrayList.remove(weakReference);
                                } else if (!zC) {
                                    zC = f0lVar2.c(sgxVar);
                                }
                            }
                        }
                        zExpandActionView |= zC;
                        if (!zExpandActionView) {
                            c(true);
                        }
                    } else {
                        if ((i & 4) == 0) {
                            c(false);
                        }
                        if (!ozkVar.hasSubMenu()) {
                            sgx sgxVar3 = new sgx(this.a, this, ozkVar);
                            ozkVar.o = sgxVar3;
                            sgxVar3.setHeaderTitle(ozkVar.e);
                        }
                        sgxVar = ozkVar.o;
                        if (z) {
                            scVar2.e(sgxVar);
                        }
                        copyOnWriteArrayList = this.u;
                        if (!copyOnWriteArrayList.isEmpty()) {
                            zC = f0lVar != null ? f0lVar.c(sgxVar) : false;
                            while (r8.hasNext()) {
                                f0lVar2 = (f0l) weakReference.get();
                                if (f0lVar2 == null) {
                                    copyOnWriteArrayList.remove(weakReference);
                                } else if (!zC) {
                                    zC = f0lVar2.c(sgxVar);
                                }
                            }
                        }
                        zExpandActionView |= zC;
                        if (!zExpandActionView) {
                            c(true);
                        }
                    }
                    return zExpandActionView;
                }
                zExpandActionView = true;
            } else {
                scVar = ozkVar.A;
                if (scVar == null && scVar.d()) {
                    zExpandActionView = true;
                } else {
                    zExpandActionView = false;
                }
            }
        } else {
            zExpandActionView = true;
        }
        scVar2 = ozkVar.A;
        if (scVar2 == null && scVar2.a()) {
            z = true;
        } else {
            z = false;
        }
        if (ozkVar.e()) {
            zExpandActionView |= ozkVar.expandActionView();
            if (zExpandActionView) {
                c(true);
            }
        } else if (ozkVar.hasSubMenu() || z) {
            if ((i & 4) == 0) {
                c(false);
            }
            if (!ozkVar.hasSubMenu()) {
                sgx sgxVar4 = new sgx(this.a, this, ozkVar);
                ozkVar.o = sgxVar4;
                sgxVar4.setHeaderTitle(ozkVar.e);
            }
            sgxVar = ozkVar.o;
            if (z) {
                scVar2.e(sgxVar);
            }
            copyOnWriteArrayList = this.u;
            if (!copyOnWriteArrayList.isEmpty()) {
                if (f0lVar != null) {
                }
                while (r8.hasNext()) {
                    f0lVar2 = (f0l) weakReference.get();
                    if (f0lVar2 == null) {
                        copyOnWriteArrayList.remove(weakReference);
                    } else if (!zC) {
                        zC = f0lVar2.c(sgxVar);
                    }
                }
            }
            zExpandActionView |= zC;
            if (!zExpandActionView) {
                c(true);
            }
        } else if ((i & 1) == 0) {
            c(true);
        }
        return zExpandActionView;
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i, boolean z, boolean z2) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ozk ozkVar = (ozk) arrayList.get(i2);
            if (ozkVar.b == i) {
                ozkVar.f(z2);
                ozkVar.setCheckable(z);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        this.w = z;
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i, boolean z) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ozk ozkVar = (ozk) arrayList.get(i2);
            if (ozkVar.b == i) {
                ozkVar.setEnabled(z);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i, boolean z) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            ozk ozkVar = (ozk) arrayList.get(i2);
            if (ozkVar.b == i) {
                int i3 = ozkVar.x;
                int i4 = (i3 & (-9)) | (z ? 0 : 8);
                ozkVar.x = i4;
                if (i3 != i4) {
                    z2 = true;
                }
            }
        }
        if (z2) {
            r(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z) {
        this.c = z;
        r(false);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f.size();
    }

    public final void t(f0l f0lVar) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.u;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            f0l f0lVar2 = (f0l) weakReference.get();
            if (f0lVar2 == null || f0lVar2 == f0lVar) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
    }

    public final void u(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(l());
        int size = this.f.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((sgx) item.getSubMenu()).u(bundle);
            }
        }
        int i2 = bundle.getInt("android:menu:expandedactionview");
        if (i2 <= 0 || (menuItemFindItem = findItem(i2)) == null) {
            return;
        }
        menuItemFindItem.expandActionView();
    }

    public final void v(Bundle bundle) {
        int size = this.f.size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((sgx) item.getSubMenu()).v(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(l(), sparseArray);
        }
    }

    public final void w(int i, CharSequence charSequence, int i2, Drawable drawable, View view) {
        if (view != null) {
            this.o = view;
            this.m = null;
            this.n = null;
        } else {
            if (i > 0) {
                this.m = this.b.getText(i);
            } else if (charSequence != null) {
                this.m = charSequence;
            }
            if (i2 > 0) {
                this.n = this.a.getDrawable(i2);
            } else if (drawable != null) {
                this.n = drawable;
            }
            this.o = null;
        }
        r(false);
    }

    public final void x() {
        this.p = false;
        if (this.q) {
            this.q = false;
            r(this.r);
        }
    }

    public final void y() {
        if (this.p) {
            return;
        }
        this.p = true;
        this.q = false;
        this.r = false;
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return a(i, i2, i3, charSequence);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, int i4) {
        return a(i, i2, i3, this.b.getString(i4));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i) {
        return addSubMenu(0, 0, 0, this.b.getString(i));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public dzk m() {
        return this;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return addSubMenu(i, i2, i3, this.b.getString(i4));
    }
}
