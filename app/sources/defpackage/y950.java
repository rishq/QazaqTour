package defpackage;

import ch.qos.logback.core.joran.action.Action;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class y950 {
    public static final char[] a;

    static {
        char[] cArr = new char[80];
        a = cArr;
        Arrays.fill(cArr, ' ');
    }

    public static void a(StringBuilder sb, int i, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                a(sb, i, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                a(sb, i, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        b(i, sb);
        if (!str.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Character.toLowerCase(str.charAt(0)));
            for (int i2 = 1; i2 < str.length(); i2++) {
                char cCharAt = str.charAt(i2);
                if (Character.isUpperCase(cCharAt)) {
                    sb2.append("_");
                }
                sb2.append(Character.toLowerCase(cCharAt));
            }
            str = sb2.toString();
        }
        sb.append(str);
        if (obj instanceof String) {
            sb.append(": \"");
            sb.append(jl50.a(new rc40(((String) obj).getBytes(ly40.a))));
            sb.append('\"');
            return;
        }
        if (obj instanceof re40) {
            sb.append(": \"");
            sb.append(jl50.a((re40) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof mu40) {
            sb.append(" {");
            c((mu40) obj, sb, i + 2);
            sb.append("\n");
            b(i, sb);
            sb.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb.append(": ");
            sb.append(obj);
            return;
        }
        sb.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        int i3 = i + 2;
        a(sb, i3, Action.KEY_ATTRIBUTE, entry.getKey());
        a(sb, i3, "value", entry.getValue());
        sb.append("\n");
        b(i, sb);
        sb.append("}");
    }

    public static void b(int i, StringBuilder sb) {
        while (i > 0) {
            int i2 = 80;
            if (i <= 80) {
                i2 = i;
            }
            sb.append(a, 0, i2);
            i -= i2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0201  */
    public static void c(mu40 mu40Var, StringBuilder sb, int i) {
        int i2;
        int i3;
        boolean zEquals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = mu40Var.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i4 = 0;
        while (true) {
            i2 = 3;
            if (i4 >= length) {
                break;
            }
            Method method3 = declaredMethods[i4];
            if (!Modifier.isStatic(method3.getModifiers()) && method3.getName().length() >= 3) {
                if (method3.getName().startsWith("set")) {
                    hashSet.add(method3.getName());
                } else if (Modifier.isPublic(method3.getModifiers()) && method3.getParameterTypes().length == 0) {
                    if (method3.getName().startsWith("has")) {
                        map.put(method3.getName(), method3);
                    } else if (method3.getName().startsWith("get")) {
                        treeMap.put(method3.getName(), method3);
                    }
                }
            }
            i4++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String strSubstring = ((String) entry.getKey()).substring(i2);
            if (!strSubstring.endsWith("List") || strSubstring.endsWith("OrBuilderList") || strSubstring.equals("List") || (method2 = (Method) entry.getValue()) == null) {
                i3 = i2;
            } else {
                i3 = i2;
                if (method2.getReturnType().equals(List.class)) {
                    a(sb, i, strSubstring.substring(0, strSubstring.length() - 4), mu40.g(method2, mu40Var, new Object[0]));
                }
                i2 = i3;
            }
            if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                a(sb, i, strSubstring.substring(0, strSubstring.length() - 3), mu40.g(method, mu40Var, new Object[0]));
            } else if (hashSet.contains("set".concat(strSubstring)) && (!strSubstring.endsWith("Bytes") || !treeMap.containsKey("get".concat(strSubstring.substring(0, strSubstring.length() - 5))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) map.get("has".concat(strSubstring));
                if (method4 != null) {
                    Object objG = mu40.g(method4, mu40Var, new Object[0]);
                    if (method5 == null) {
                        if (objG instanceof Boolean) {
                            if (((Boolean) objG).booleanValue()) {
                                a(sb, i, strSubstring, objG);
                            }
                        } else if (objG instanceof Integer) {
                            if (((Integer) objG).intValue() != 0) {
                                a(sb, i, strSubstring, objG);
                            }
                        } else if (objG instanceof Float) {
                            if (Float.floatToRawIntBits(((Float) objG).floatValue()) != 0) {
                                a(sb, i, strSubstring, objG);
                            }
                        } else if (!(objG instanceof Double)) {
                            if (objG instanceof String) {
                                zEquals = objG.equals("");
                            } else if (objG instanceof re40) {
                                zEquals = objG.equals(re40.c);
                            } else if (objG instanceof v140) {
                                if (objG != ((mu40) ((mu40) ((v140) objG)).c(6, null))) {
                                    a(sb, i, strSubstring, objG);
                                }
                            } else if (!(objG instanceof Enum) || ((Enum) objG).ordinal() != 0) {
                                a(sb, i, strSubstring, objG);
                            }
                            if (!zEquals) {
                                a(sb, i, strSubstring, objG);
                            }
                        } else if (Double.doubleToRawLongBits(((Double) objG).doubleValue()) != 0) {
                            a(sb, i, strSubstring, objG);
                        }
                    } else if (((Boolean) mu40.g(method5, mu40Var, new Object[0])).booleanValue()) {
                        a(sb, i, strSubstring, objG);
                    }
                }
            }
            i2 = i3;
        }
        ul50 ul50Var = mu40Var.zzc;
        if (ul50Var != null) {
            for (int i5 = 0; i5 < ul50Var.a; i5++) {
                a(sb, i, String.valueOf(ul50Var.b[i5] >>> 3), ul50Var.c[i5]);
            }
        }
    }
}
