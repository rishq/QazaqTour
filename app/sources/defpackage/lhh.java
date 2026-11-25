package defpackage;

import android.content.Context;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class lhh {
    public static final HashMap b;
    public HashMap a = new HashMap();

    static {
        HashMap map = new HashMap();
        b = map;
        try {
            map.put("KeyAttribute", chh.class.getConstructor(null));
            map.put("KeyPosition", uhh.class.getConstructor(null));
            map.put("KeyCycle", ghh.class.getConstructor(null));
            map.put("KeyTimeCycle", xhh.class.getConstructor(null));
            map.put("KeyTrigger", zhh.class.getConstructor(null));
        } catch (NoSuchMethodException e) {
            Log.e("KeyFrames", "unable to load", e);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public lhh(Context context, XmlResourceParser xmlResourceParser) {
        HashMap map;
        HashMap map2;
        vgh xhhVar;
        try {
            int eventType = xmlResourceParser.getEventType();
            vgh vghVar = null;
            while (eventType != 1) {
                if (eventType == 2) {
                    String name = xmlResourceParser.getName();
                    if (b.containsKey(name)) {
                        switch (name.hashCode()) {
                            case -300573030:
                                if (!name.equals("KeyTimeCycle")) {
                                    throw new NullPointerException("Key " + name + " not found");
                                }
                                xhhVar = new xhh();
                                xhhVar.e(context, Xml.asAttributeSet(xmlResourceParser));
                                b(xhhVar);
                                vghVar = xhhVar;
                                break;
                                break;
                            case -298435811:
                                if (!name.equals("KeyAttribute")) {
                                    throw new NullPointerException("Key " + name + " not found");
                                }
                                xhhVar = new chh();
                                xhhVar.e(context, Xml.asAttributeSet(xmlResourceParser));
                                b(xhhVar);
                                vghVar = xhhVar;
                                break;
                                break;
                            case 540053991:
                                if (!name.equals("KeyCycle")) {
                                    throw new NullPointerException("Key " + name + " not found");
                                }
                                xhhVar = new ghh();
                                xhhVar.e(context, Xml.asAttributeSet(xmlResourceParser));
                                b(xhhVar);
                                vghVar = xhhVar;
                                break;
                                break;
                            case 1153397896:
                                if (!name.equals("KeyPosition")) {
                                    throw new NullPointerException("Key " + name + " not found");
                                }
                                xhhVar = new uhh();
                                xhhVar.e(context, Xml.asAttributeSet(xmlResourceParser));
                                b(xhhVar);
                                vghVar = xhhVar;
                                break;
                                break;
                            case 1308496505:
                                if (!name.equals("KeyTrigger")) {
                                    throw new NullPointerException("Key " + name + " not found");
                                }
                                xhhVar = new zhh();
                                xhhVar.e(context, Xml.asAttributeSet(xmlResourceParser));
                                b(xhhVar);
                                vghVar = xhhVar;
                                break;
                                break;
                            default:
                                throw new NullPointerException("Key " + name + " not found");
                        }
                    }
                    if (name.equalsIgnoreCase("CustomAttribute")) {
                        if (vghVar != null && (map2 = vghVar.e) != null) {
                            l76.e(context, xmlResourceParser, map2);
                        }
                    } else if (name.equalsIgnoreCase("CustomMethod") && vghVar != null && (map = vghVar.e) != null) {
                        l76.e(context, xmlResourceParser, map);
                    }
                } else if (eventType == 3 && "KeyFrameSet".equals(xmlResourceParser.getName())) {
                    return;
                }
                eventType = xmlResourceParser.next();
            }
        } catch (IOException e) {
            Log.e("KeyFrames", "Error parsing XML resource", e);
        } catch (XmlPullParserException e2) {
            Log.e("KeyFrames", "Error parsing XML resource", e2);
        }
    }

    public final void a(yal yalVar) {
        ArrayList arrayList = yalVar.w;
        HashMap map = this.a;
        ArrayList arrayList2 = (ArrayList) map.get(Integer.valueOf(yalVar.c));
        if (arrayList2 != null) {
            arrayList.addAll(arrayList2);
        }
        ArrayList<vgh> arrayList3 = (ArrayList) map.get(-1);
        if (arrayList3 != null) {
            for (vgh vghVar : arrayList3) {
                String str = ((r76) yalVar.b.getLayoutParams()).Y;
                String str2 = vghVar.c;
                if ((str2 == null || str == null) ? false : str.matches(str2)) {
                    arrayList.add(vghVar);
                }
            }
        }
    }

    public final void b(vgh vghVar) {
        HashMap map = this.a;
        if (!map.containsKey(Integer.valueOf(vghVar.b))) {
            map.put(Integer.valueOf(vghVar.b), new ArrayList());
        }
        ArrayList arrayList = (ArrayList) map.get(Integer.valueOf(vghVar.b));
        if (arrayList != null) {
            arrayList.add(vghVar);
        }
    }
}
