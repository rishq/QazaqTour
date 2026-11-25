package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class q6x {
    public SparseArray a = new SparseArray();
    public int b;

    public q6x(Context context, XmlResourceParser xmlResourceParser) {
        this.b = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), dwr.s);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == 0) {
                this.b = typedArrayObtainStyledAttributes.getResourceId(index, this.b);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        try {
            int eventType = xmlResourceParser.getEventType();
            o6x o6xVar = null;
            while (eventType != 1) {
                if (eventType == 2) {
                    String name = xmlResourceParser.getName();
                    switch (name.hashCode()) {
                        case 80204913:
                            if (name.equals("State")) {
                                o6xVar = new o6x(context, xmlResourceParser);
                                this.a.put(o6xVar.a, o6xVar);
                            }
                            break;
                        case 1301459538:
                            name.equals("LayoutDescription");
                            break;
                        case 1382829617:
                            name.equals("StateSet");
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                p6x p6xVar = new p6x(context, xmlResourceParser);
                                if (o6xVar != null) {
                                    o6xVar.b.add(p6xVar);
                                }
                            }
                            break;
                    }
                } else if (eventType == 3 && "StateSet".equals(xmlResourceParser.getName())) {
                    return;
                }
                eventType = xmlResourceParser.next();
            }
        } catch (IOException e) {
            Log.e("ConstraintLayoutStates", "Error parsing XML resource", e);
        } catch (XmlPullParserException e2) {
            Log.e("ConstraintLayoutStates", "Error parsing XML resource", e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:68:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c3  */
    public int a(int i) {
        SparseArray sparseArray = this.a;
        int i2 = 0;
        if (-1 == i) {
            o6x o6xVar = i == -1 ? (o6x) sparseArray.valueAt(0) : (o6x) sparseArray.get(-1);
            if (o6xVar != null) {
                ArrayList arrayList = o6xVar.b;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        i2 = -1;
                        break;
                    }
                    p6x p6xVar = (p6x) arrayList.get(i2);
                    float f = p6xVar.d;
                    float f2 = p6xVar.c;
                    float f3 = p6xVar.b;
                    float f4 = p6xVar.a;
                    if ((Float.isNaN(f4) || -1.0f >= f4) && ((Float.isNaN(f3) || -1.0f >= f3) && ((Float.isNaN(f2) || -1.0f <= f2) && (Float.isNaN(f) || -1.0f <= f)))) {
                        break;
                    }
                    i2++;
                }
                if (-1 != i2) {
                    return i2 == -1 ? o6xVar.c : ((p6x) arrayList.get(i2)).e;
                }
            }
        } else {
            o6x o6xVar2 = (o6x) sparseArray.get(i);
            if (o6xVar2 != null) {
                ArrayList arrayList2 = o6xVar2.b;
                while (i2 < arrayList2.size()) {
                    p6x p6xVar2 = (p6x) arrayList2.get(i2);
                    float f5 = p6xVar2.d;
                    float f6 = p6xVar2.c;
                    float f7 = p6xVar2.b;
                    float f8 = p6xVar2.a;
                    if ((Float.isNaN(f8) || -1.0f >= f8) && ((Float.isNaN(f7) || -1.0f >= f7) && ((Float.isNaN(f6) || -1.0f <= f6) && (Float.isNaN(f5) || -1.0f <= f5)))) {
                        return i2 == -1 ? o6xVar2.c : ((p6x) arrayList2.get(i2)).e;
                    }
                    i2++;
                }
                i2 = -1;
                if (i2 == -1) {
                }
            }
        }
        return -1;
    }
}
