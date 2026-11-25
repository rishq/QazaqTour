package defpackage;

import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.View;
import coil.memory.MemoryCache$Key;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ih3 implements t8, uv20 {
    public int b;
    public Object c;

    public /* synthetic */ ih3(int i, Object obj) {
        this.c = obj;
        this.b = i;
    }

    public static ih3 g(Resources resources, int i, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        XmlResourceParser xml = resources.getXml(i);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        name.getClass();
        if (name.equals("gradient")) {
            return new ih3(0, oie.u(resources, xml, attributeSetAsAttributeSet, theme));
        }
        if (name.equals("selector")) {
            return new ih3(k05.b(resources, xml, attributeSetAsAttributeSet, theme).getDefaultColor(), null);
        }
        throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
    }

    public void a(long j) {
        if (f(j)) {
            return;
        }
        int i = this.b;
        long[] jArrCopyOf = (long[]) this.c;
        if (i >= jArrCopyOf.length) {
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, Math.max(i + 1, jArrCopyOf.length * 2));
            this.c = jArrCopyOf;
        }
        jArrCopyOf[i] = j;
        if (i >= this.b) {
            this.b = i + 1;
        }
    }

    @Override // defpackage.uv20
    public synchronized void b(int i) {
        if (i >= 10 && i != 20) {
            d();
        }
    }

    @Override // defpackage.uv20
    public synchronized void c(MemoryCache$Key memoryCache$Key, Bitmap bitmap, Map map, int i) {
        try {
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.c;
            Object arrayList = linkedHashMap.get(memoryCache$Key);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(memoryCache$Key, arrayList);
            }
            ArrayList arrayList2 = (ArrayList) arrayList;
            int iIdentityHashCode = System.identityHashCode(bitmap);
            h2s h2sVar = new h2s(iIdentityHashCode, new WeakReference(bitmap), map, i);
            int size = arrayList2.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    arrayList2.add(h2sVar);
                    break;
                }
                h2s h2sVar2 = (h2s) arrayList2.get(i2);
                if (i >= h2sVar2.d) {
                    if (h2sVar2.a != iIdentityHashCode || h2sVar2.b.get() != bitmap) {
                        arrayList2.add(i2, h2sVar);
                        break;
                    } else {
                        arrayList2.set(i2, h2sVar);
                        break;
                    }
                }
                i2++;
            }
            int i3 = this.b;
            this.b = i3 + 1;
            if (i3 >= 10) {
                d();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void d() {
        this.b = 0;
        Iterator it = ((LinkedHashMap) this.c).values().iterator();
        while (it.hasNext()) {
            ArrayList arrayList = (ArrayList) it.next();
            if (arrayList.size() <= 1) {
                h2s h2sVar = (h2s) CollectionsKt.firstOrNull(arrayList);
                if ((h2sVar != null ? (Bitmap) h2sVar.b.get() : null) == null) {
                    it.remove();
                }
            } else {
                int size = arrayList.size();
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    int i3 = i2 - i;
                    if (((h2s) arrayList.get(i3)).b.get() == null) {
                        arrayList.remove(i3);
                        i++;
                    }
                }
                if (arrayList.isEmpty()) {
                    it.remove();
                }
            }
        }
    }

    @Override // defpackage.uv20
    public synchronized fyk e(MemoryCache$Key memoryCache$Key) {
        try {
            ArrayList arrayList = (ArrayList) ((LinkedHashMap) this.c).get(memoryCache$Key);
            fyk fykVar = null;
            if (arrayList == null) {
                return null;
            }
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                h2s h2sVar = (h2s) arrayList.get(i);
                Bitmap bitmap = (Bitmap) h2sVar.b.get();
                fyk fykVar2 = bitmap != null ? new fyk(bitmap, h2sVar.c) : null;
                if (fykVar2 != null) {
                    fykVar = fykVar2;
                    break;
                }
            }
            int i2 = this.b;
            this.b = i2 + 1;
            if (i2 >= 10) {
                d();
            }
            return fykVar;
        } catch (Throwable th) {
            throw th;
        }
    }

    public boolean f(long j) {
        int i = this.b;
        for (int i2 = 0; i2 < i; i2++) {
            if (((long[]) this.c)[i2] == j) {
                return true;
            }
        }
        return false;
    }

    public boolean h() {
        return this.b < ((ArrayList) this.c).size();
    }

    public void i(long j) {
        int i = this.b;
        int i2 = 0;
        while (i2 < i) {
            if (j == ((long[]) this.c)[i2]) {
                int i3 = this.b - 1;
                while (i2 < i3) {
                    long[] jArr = (long[]) this.c;
                    int i4 = i2 + 1;
                    jArr[i2] = jArr[i4];
                    i2 = i4;
                }
                this.b--;
                return;
            }
            i2++;
        }
    }

    @Override // defpackage.t8
    public boolean p(View view) {
        ((BottomSheetBehavior) this.c).F(this.b);
        return true;
    }
}
