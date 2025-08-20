import org.sosy_lab.sv_benchmarks.Verifier;

import java.util.Random;

public class Main {


    public static void main(String[] args) {
        testConstructor();
        testAddFirst0();
        testAddBefore0();
        testAddAfter0();
        testAddLast0();
        testFilterName();
    }

    public static void testConstructor() {
        AbstractOioChannel aio = new AbstractOioChannel(null);
        DefaultChannelPipeline o = new DefaultChannelPipeline(aio);
        Verifier.assume(cex_harness(o));
        DefaultChannelPipelineNew n = new DefaultChannelPipelineNew(aio);
        assert updated_check(o, n);
    }

    public static void testAddFirst0() {
        DefaultChannelPipeline o = nondetDefaultChannelPipeline(0);
        DefaultChannelPipelineNew n = nondetDefaultChannelPipelineNew(0);
        Verifier.assume(updated_check(o, n));
        AbstractChannelHandlerContext v0 = nondetContext(0);
        o.addFirst0(v0);
        Verifier.assume(cex_harness(o));
        n.addFirst0(v0);
        assert(updated_check(o, n));
    }

    public static void testAddBefore0() {
        DefaultChannelPipeline o = nondetDefaultChannelPipeline(1);
        DefaultChannelPipelineNew n = nondetDefaultChannelPipelineNew(1);
        Verifier.assume(updated_check(o, n));
        AbstractChannelHandlerContext v0 = nondetExistingContext(o);
        AbstractChannelHandlerContext v0_prime = nondetExistingContext(n);
        Verifier.assume(v0 != null && v0_prime != null);
        AbstractChannelHandlerContext v1 = nondetFreshContext(o);
        AbstractChannelHandlerContext v1_prime = nondetFreshContext(o);
        Verifier.assume(v1.equals(v1_prime));
        o.addBefore0(v0, v1);
        Verifier.assume(cex_harness(o));
        n.addBefore0(v0_prime, v1_prime);
        assert(updated_check(o, n));
    }

    public static void testAddAfter0() {
        DefaultChannelPipeline o = nondetDefaultChannelPipeline(1);
        DefaultChannelPipelineNew n = nondetDefaultChannelPipelineNew(1);
        Verifier.assume(updated_check(o, n));
        AbstractChannelHandlerContext v0 = nondetExistingContext(o);
        AbstractChannelHandlerContext v0_prime = nondetExistingContext(n);
        Verifier.assume(v0 != null && v0_prime != null);
        AbstractChannelHandlerContext v1 = nondetFreshContext(o);
        AbstractChannelHandlerContext v1_prime = nondetFreshContext(o);
        Verifier.assume(v1.equals(v1_prime));
        o.addAfter0(v0, v1);
        Verifier.assume(cex_harness(o));
        n.addAfter0(v0_prime, v1_prime);
        assert(updated_check(o, n));
    }

    public static void testAddLast0() {
        DefaultChannelPipeline o = nondetDefaultChannelPipeline(0);
        DefaultChannelPipelineNew n = nondetDefaultChannelPipelineNew(0);
        Verifier.assume(updated_check(o, n));
        AbstractChannelHandlerContext v0 = nondetContext(0);
        o.addLast0(v0);
        Verifier.assume(cex_harness(o));
        n.addLast0(v0);
        assert(updated_check(o, n));
    }

    public static void testRemove0() {
        DefaultChannelPipeline o = nondetDefaultChannelPipeline(2);
        DefaultChannelPipelineNew n = nondetDefaultChannelPipelineNew(2);
        Verifier.assume(updated_check(o, n));
        AbstractChannelHandlerContext v0 = nondetExistingContext(o);
        AbstractChannelHandlerContext v0_prime = nondetExistingContext(n);
        Verifier.assume(v0 != null && v0_prime != null);
        Verifier.assume(v0.equals(v0_prime));
        o.remove0(v0);
        Verifier.assume(cex_harness(o));
        n.remove0(v0_prime);
        assert(updated_check(o, n));
    }

    public static void testFilterName() {
        DefaultChannelPipeline o = nondetDefaultChannelPipeline(2);
        DefaultChannelPipelineNew n = nondetDefaultChannelPipelineNew(2);
        Verifier.assume(updated_check(o, n));
        String v0 = nondetStringFull(Verifier.nondetInt());
        DummyHandler v1 = new DummyHandler();
        String r1 = o.filterName(v0, v1);
        Verifier.assume(cex_harness(o));
        String r2 = n.filterName(v0, v1);
        assert(Utils.obj_equals(r1, r2));
        assert(updated_check(o, n));
    }

    public static AbstractChannelHandlerContext nondetContext(int depth) {
        String v0 = nondetString(Verifier.nondetInt());
        DefaultChannelPipeline v1 = nondetDefaultChannelPipeline(0);
        return new DefaultChannelHandlerContext(v1, null, v0, new DummyHandler());
    }

    public static AbstractChannelHandlerContext nondetContextFull(int depth) {
        String v0 = nondetStringFull(Verifier.nondetInt());
        DefaultChannelPipeline v1 = nondetDefaultChannelPipeline(0);
        return new DefaultChannelHandlerContext(v1, null, v0, new DummyHandler());
    }

    public static DefaultChannelPipeline nondetDefaultChannelPipeline(int depth) {
        AbstractOioChannel v0 = new AbstractOioChannel(null);
        DefaultChannelPipeline r = new DefaultChannelPipeline(v0);
        int i = 0;
        String prev = null;
        while (i < depth) {
            if (Verifier.nondetBoolean()) {
                AbstractChannelHandlerContext v2 = nondetContext(depth);
                Verifier.assume(!Utils.obj_equals(v2.name, prev));
                prev = v2.name;
                r.addFirst0(v2);
            }
            i++;
        }
        return r;
    }

    public static DefaultChannelPipeline nondetDefaultChannelPipelineFull(int depth) {
        AbstractOioChannel v0 = new AbstractOioChannel(null);
        DefaultChannelPipeline r = new DefaultChannelPipeline(v0);
        int i = 0;
        String prev = null;
        while (i < depth) {
            if (Verifier.nondetBoolean()) {
                AbstractChannelHandlerContext v2 = nondetContextFull(depth);
                // had to manually add this assumption because the class assumes this function is called
                // when the new context to be added has a different name from previous ones.
                Verifier.assume(!Utils.obj_equals(v2.name, prev));
                prev = v2.name;
                r.addFirst0(v2);
            }
            i++;
        }
        return r;
    }

    public static AbstractChannelHandlerContext nondetExistingContext(DefaultChannelPipeline o) {
        AbstractChannelHandlerContext ctxNew = o.head.next;
        if (Verifier.nondetBoolean()) {
            if (!Utils.obj_equals(ctxNew, o.tail)) {
                return ctxNew;
            }
        }
        return null;
    }

    public static AbstractChannelHandlerContext nondetExistingContext(DefaultChannelPipelineNew o) {
        AbstractChannelHandlerContext ctxNew = o.head.next;
        if (Verifier.nondetBoolean()) {
            if (!Utils.obj_equals(ctxNew, o.tail)) {
                return ctxNew;
            }
        }
        return null;
    }

    public static AbstractChannelHandlerContext nondetFreshContext(DefaultChannelPipeline o) {
        String v0 = nondetFreshString(Verifier.nondetInt());
        DefaultChannelPipeline v1 = nondetDefaultChannelPipeline(0);
        return new DefaultChannelHandlerContext(v1, null, v0, new DummyHandler());
    }

    public static DefaultChannelPipelineNew nondetDefaultChannelPipelineNew(int depth) {
        DefaultChannelPipeline v0 = nondetDefaultChannelPipelineFull(depth);
        Map<String, AbstractChannelHandlerContext> v1 = nondetMap_String_AbstractChannelHandlerContext(depth);
        DefaultChannelPipelineNew r = new DefaultChannelPipelineNew(v0.channel, v0.head, v0.tail, v1);
        return r;
    }

    public static boolean cex_harness(DefaultChannelPipeline o) {
        DefaultChannelPipelineNew n = nondetDefaultChannelPipelineNew(2);
        return updated_check(o, n);
    }

    public static Map<String, AbstractChannelHandlerContext> nondetMap_String_AbstractChannelHandlerContext(int depth) {
        Map<String, AbstractChannelHandlerContext> r = new Map<>();
        int i = 0;
        while(i < depth) {
            if (Verifier.nondetBoolean()) {
                String v0 = nondetStringFull(Verifier.nondetInt());
                AbstractChannelHandlerContext v1 = nondetContextFull(depth);
                r.put(v1.name, v1);
            }
            i++;
        }
        return r;
    }

    public static boolean equalContexts(DefaultChannelPipeline o, DefaultChannelPipelineNew n) {
        if (!Utils.obj_equals(o.head, n.head)) return false;
        if (!Utils.obj_equals(o.tail, n.tail)) return false;
        AbstractChannelHandlerContext ctxOrig = o.head.next;
        AbstractChannelHandlerContext ctxNew = n.head.next;
        for (;;) {
            assert ctxOrig != null;
            if (!Utils.obj_equals(ctxOrig, ctxNew))
                return false;
            if (Utils.obj_equals(ctxOrig, o.tail))
                break;
            ctxOrig = ctxOrig.next;
            ctxNew = ctxNew.next;
        }
        return true;
    }

    public static boolean updated_check(DefaultChannelPipeline o, DefaultChannelPipelineNew n) {
        return equalContexts(o, n) && check(o, n);
    }

    public static boolean eq_int(int v0, int v1) {
        return v0 == v1;
    }
    public static boolean check(DefaultChannelPipeline o, DefaultChannelPipelineNew n) {
        AbstractChannelHandlerContext ctxNew = n.head.next;
        int totalHandlers = 0;
        for (;;) {
            if (!Utils.obj_equals(ctxNew, n.tail))
                totalHandlers++;
            else
                break;
            if (!Utils.obj_equals(ctxNew, n.name2ctx.get(ctxNew.name)))
                return false;
            ctxNew = ctxNew.next;
        }

        return eq_int(n.name2ctx.size(), totalHandlers);
    }

    public static String nondetString(int i) {
        if (i == 0) return "a";
        if (i == 1) return "b";
        if (i == 2) return "c";
        if (i == 3) return "d";
        return "e";
    }

    public static String nondetFreshString(int i) {
        if (i == 0) return "f";
        if (i == 1) return "g";
        if (i == 2) return "h";
        if (i == 3) return "i";
        return "j";
    }

    public static String nondetStringFull(int i) {
        if (i == 0) return "a";
        if (i == 1) return "b";
        if (i == 2) return "c";
        if (i == 3) return "d";
        if (i == 4) return "e";
        if (i == 5) return "f";
        if (i == 6) return "g";
        if (i == 7) return "h";
        if (i == 8) return "i";
        return "j";
    }

    public static String generateRandomString(int i) {
            if (i == 0)
                return "a";
            else
                return "b";
    }

    public static Map<String, AbstractChannelHandlerContext>  generateName2Ctx(String name, boolean add, DefaultChannelHandlerContext ctx) {
        Map<String, AbstractChannelHandlerContext> name2ctx = new Map<>();
        if (add) {
            name2ctx.put(name, ctx);
        }
        return name2ctx;
    }

    public static DefaultChannelHandlerContext generateRandomContext(DefaultChannelPipeline pipeline, String name, DummyHandler h) {
        return new DefaultChannelHandlerContext(pipeline, null, name, h);
    }


}