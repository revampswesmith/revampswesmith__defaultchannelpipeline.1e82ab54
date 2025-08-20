/*
 * Copyright 2012 The Netty Project
 *
 * The Netty Project licenses this file to you under the Apache License,
 * version 2.0 (the "License"); you may not use this file except in compliance
 * with the License. You may obtain a copy of the License at:
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS, WITHOUT
 * WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the
 * License for the specific language governing permissions and limitations
 * under the License.
 */
import java.net.SocketAddress;
import java.util.NoSuchElementException;
import java.util.concurrent.Future;

/**
 * The default {@link ChannelPipeline} implementation.  It is usually created
 * by a {@link Channel} implementation when the {@link Channel} is created.
 */
public class DefaultChannelPipelineNew implements ChannelPipeline {

    public AbstractOioChannel channel;

    public AbstractChannelHandlerContext head;
    public AbstractChannelHandlerContext tail;
    public Map<String, AbstractChannelHandlerContext> name2ctx;

    /**
     * @see #findInvoker(EventExecutorGroup)
     */
    private Map<EventExecutorGroup, ChannelHandlerInvoker> childInvokers;

    public DefaultChannelPipelineNew(AbstractOioChannel v0,
                                     AbstractChannelHandlerContext v1,
                                     AbstractChannelHandlerContext v2,
                                     Map<String, AbstractChannelHandlerContext> v3) {
        channel = v0;
        head = v1;
        tail = v2;
        name2ctx = v3;
    }

    public DefaultChannelPipelineNew(AbstractOioChannel channel) {
        if (channel == null) {
            return;
        }
        this.channel = channel;

        tail = new TailContext(this);
        head = new HeadContext(this);

        head.next = tail;
        tail.prev = head;
        name2ctx = new Map<>();
    }

    public void VOLT_DefaultChannelPipelineNewCons(AbstractChannelHandlerContext ctx, Map<String, AbstractChannelHandlerContext> n2ctx) {
        this.tail = new TailContext(this);
        this.head = new HeadContext(this);
        this.head.next = this.tail;
        this.tail.prev = this.head;
        if (ctx != null) {
            this.head.next = ctx;
            assert (this.head.next != null);
            ctx.prev = head;
            ctx.next = this.tail;
            assert (ctx.next != null);
            this.tail.prev = ctx;
            assert (ctx.next != null);
        }
        this.name2ctx = n2ctx;
    }

    @Override
    public AbstractOioChannel channel() {
        return channel;
    }

    @Override
    public ChannelPipeline addFirst(String name, ChannelHandler handler) {
        return addFirst((ChannelHandlerInvoker) null, name, handler);
    }

    @Override
    public ChannelPipeline addFirst(EventExecutorGroup group, String name, ChannelHandler handler) {
        name = filterName(name, handler);
        if (name == null)
            return this;
        addFirst0(new DefaultChannelHandlerContext(null, findInvoker(group), name, handler));
        return this;
    }


    public ChannelPipeline addFirst(ChannelHandlerInvoker invoker, String name, ChannelHandler handler) {
        name = filterName(name, handler);
        if (name == null)
            return this;
        addFirst0(new DefaultChannelHandlerContext(null, invoker, name, handler));
        return this;
    }

    public void addFirst0(AbstractChannelHandlerContext newCtx) {
        checkMultiplicity(newCtx);

        AbstractChannelHandlerContext nextCtx = head.next;
        newCtx.prev = head;
        newCtx.next = nextCtx;
        nextCtx.prev = newCtx;
        head.next = newCtx;
        name2ctx.put(newCtx.name, newCtx);
    }

//    @Override
//    public ChannelPipeline addLast(String name, ChannelHandler handler) {
//        return this;
//    }
//
//    @Override
//    public ChannelPipeline addLast(EventExecutorGroup group, String name, ChannelHandler handler) {
//        return this;
//    }
//
//    public ChannelPipeline addLast(ChannelHandlerInvoker invoker, String name, ChannelHandler handler) {
//        return this;
//    }

    @Override
    public ChannelPipeline addLast(String name, ChannelHandler handler) {
        return addLast((ChannelHandlerInvoker) null, name, handler);
    }


    @Override
    public ChannelPipeline addLast(EventExecutorGroup group, String name, ChannelHandler handler) {
        name = filterName(name, handler);
        if (name == null)
            return this;
        addLast0(new DefaultChannelHandlerContext(null, findInvoker(group), name, handler));
        return this;
    }


    public ChannelPipeline addLast(ChannelHandlerInvoker invoker, String name, ChannelHandler handler) {
        name = filterName(name, handler);
        if (name == null)
            return this;
        addLast0(new DefaultChannelHandlerContext(null, invoker, name, handler));
        return this;
    }

    public void addLast0(AbstractChannelHandlerContext newCtx) {
        checkMultiplicity(newCtx);
        AbstractChannelHandlerContext last = tail.prev;
        newCtx.prev = last;
        newCtx.next = tail;
        last.next = newCtx;
        name2ctx.put(newCtx.name, newCtx);
    }

    @Override
    public ChannelPipeline addBefore(String baseName, String name, ChannelHandler handler) {
        return addBefore((ChannelHandlerInvoker) null, baseName, name, handler);
    }

    @Override
    public ChannelPipeline addBefore(EventExecutorGroup group, String baseName, String name, ChannelHandler handler) {
        AbstractChannelHandlerContext ctx = getContextOrDie(baseName);
        if (ctx == null)
            return this;
        name = filterName(name, handler);
        if (name == null)
            return this;
        addBefore0(ctx, new DefaultChannelHandlerContext(null, findInvoker(group), name, handler));
        return this;
    }

    public ChannelPipeline addBefore(
            ChannelHandlerInvoker invoker, String baseName, String name, ChannelHandler handler) {
        AbstractChannelHandlerContext ctx = getContextOrDie(baseName);
        if (ctx == null)
            return this;
        name = filterName(name, handler);
        if (name == null)
            return this;
        addBefore0(ctx, new DefaultChannelHandlerContext(null, invoker, name, handler));
        return this;
    }

    public void addBefore0(
             AbstractChannelHandlerContext ctx, AbstractChannelHandlerContext newCtx) {
        checkMultiplicity(newCtx);
        ctx.prev.next = newCtx;
        newCtx.prev = ctx.prev;
        newCtx.next = ctx;
        ctx.prev = newCtx;
        name2ctx.put(newCtx.name, newCtx);
    }
    @Override
    public ChannelPipeline addAfter(String baseName, String name, ChannelHandler handler) {
        return addAfter((ChannelHandlerInvoker) null, baseName, name, handler);
    }

    @Override
    public ChannelPipeline addAfter(EventExecutorGroup group, String baseName, String name, ChannelHandler handler) {
        AbstractChannelHandlerContext ctx = getContextOrDie(baseName);
        if (ctx == null)
            return this;
        name = filterName(name, handler);
        if (name == null)
            return this;
        addAfter0(ctx, new DefaultChannelHandlerContext(null, findInvoker(group), name, handler));
        return this;
    }

    public ChannelPipeline addAfter(
            ChannelHandlerInvoker invoker, String baseName, String name, ChannelHandler handler) {
        AbstractChannelHandlerContext ctx = getContextOrDie(baseName);
        if (ctx == null)
            return this;
        name = filterName(name, handler);
        if (name == null)
            return this;
        addAfter0(ctx, new DefaultChannelHandlerContext(null, invoker, name, handler));
        return this;
    }


    public void addAfter0(AbstractChannelHandlerContext ctx, AbstractChannelHandlerContext newCtx) {
        checkMultiplicity(newCtx);

        ctx.next.prev = newCtx;
        newCtx.next = ctx.next;
        newCtx.prev = ctx;
        ctx.next = newCtx;
        name2ctx.put(newCtx.name, newCtx);

    }
    @Override
    public ChannelPipeline addFirst(ChannelHandler... handlers) {
        return addFirst((ChannelHandlerInvoker) null, handlers);
    }

    @Override
    public ChannelPipeline addFirst(EventExecutorGroup group, ChannelHandler... handlers) {
        if (handlers == null) {
            return this;
        }
        if (handlers.length == 0 || handlers[0] == null) {
            return this;
        }

        int size;
        for (size = 1; size < handlers.length; size ++) {
            if (handlers[size] == null) {
                break;
            }
        }

        for (int i = size - 1; i >= 0; i --) {
            ChannelHandler h = handlers[i];
            addFirst(group, generateName(h), h);
        }

        return this;
    }

    public ChannelPipeline addFirst(ChannelHandlerInvoker invoker, ChannelHandler... handlers) {
        if (handlers == null) {
            return this;
        }
        if (handlers.length == 0 || handlers[0] == null) {
            return this;
        }

        int size;
        for (size = 1; size < handlers.length; size ++) {
            if (handlers[size] == null) {
                break;
            }
        }

        for (int i = size - 1; i >= 0; i --) {
            ChannelHandler h = handlers[i];
            addFirst(invoker, null, h);
        }

        return this;
    }

    private AbstractChannelHandlerContext getLast() {
        AbstractChannelHandlerContext ctx = this.head;
        for(;;) {
            if (ctx.next == null)
                return ctx;
            ctx = ctx.next;
        }
    }

    @Override
    public ChannelPipeline addLast(ChannelHandler... handlers) {
        return addLast((ChannelHandlerInvoker) null, handlers);
    }

    public ChannelPipeline addLast(EventExecutorGroup group, ChannelHandler... handlers) {
        if (handlers == null) {
            return this;
        }

        for (ChannelHandler h: handlers) {
            if (h == null) {
                break;
            }
            addLast(group, generateName(h), h);
        }

        return this;
    }

    public ChannelPipeline addLast(ChannelHandlerInvoker invoker, ChannelHandler... handlers) {
        if (handlers == null) {
            return this;
        }

        for (ChannelHandler h: handlers) {
            if (h == null) {
                break;
            }
            addLast(invoker, null, h);
        }

        return this;
    }

    // No need for synchronization because it is always executed in a synchronized(this) block.
    private ChannelHandlerInvoker findInvoker(EventExecutorGroup group) {
        if (group == null) {
            return null;
        }

        // Lazily initialize the data structure that maps an EventExecutorGroup to a ChannelHandlerInvoker.
        Map<EventExecutorGroup, ChannelHandlerInvoker> childInvokers = this.childInvokers;
        if (childInvokers == null) {
            childInvokers = this.childInvokers = new Map<EventExecutorGroup, ChannelHandlerInvoker>();
        }

        // Pick one of the child executors and remember its invoker
        // so that the same invoker is used to fire events for the same channel.
        ChannelHandlerInvoker  invoker = childInvokers.get(group);
        if (invoker == null) {
            EventExecutor executor = group.next();
            invoker = new DefaultChannelHandlerInvoker(executor);
            childInvokers.put(group, invoker);
        }

        return invoker;
    }

    String generateName(ChannelHandler handler) {
        return generateName0(handler.getClass());
    }

    public void decrementPendingOutboundBytes(int size) {
        //no-op
    }

    private static String simpleClassName(Class<?> clazz) {
        if (clazz == null)
            throw new NullPointerException("clazz");
        String className = clazz.getName();
        int lastDotIdx = className.lastIndexOf('.');
        if (lastDotIdx > -1) {
            return className.substring(lastDotIdx + 1);
        }
        return className;
    }

    private static String generateName0(Class<?> handlerType) {
        return simpleClassName(handlerType) + "#0";
    }

    @Override
    public ChannelPipeline remove(ChannelHandler handler) {
        remove(getContextOrDie(handler));
        return this;
    }

    @Override
    public ChannelHandler remove(String name) {
        return remove(getContextOrDie(name)).handler();
    }

    @SuppressWarnings("unchecked")
    @Override
    public <T extends ChannelHandler> T remove(Class<T> handlerType) {
        return (T) remove(getContextOrDie(handlerType)).handler();
    }

    private AbstractChannelHandlerContext remove(final AbstractChannelHandlerContext ctx) {
        assert ctx != head && ctx != tail;

        AbstractChannelHandlerContext context;
        if (!ctx.channel().isRegistered() || ctx.executor().inEventLoop()) {
            remove0(ctx);
            return ctx;
        } else {
            remove0(ctx);
            context = ctx;
        }

        return context;
    }

    public void remove0(AbstractChannelHandlerContext ctx) {
        AbstractChannelHandlerContext prev = ctx.prev;
        AbstractChannelHandlerContext next = ctx.next;
        prev.next = next;
        next.prev = prev;
        name2ctx.remove(ctx.name);
//        callHandlerRemoved(ctx);
    }

    @Override
    public ChannelHandler removeFirst() {
        if (head.next == tail) {
            return null;
        }
        return remove(head.next).handler();
    }

    @Override
    public ChannelHandler removeLast() {
        if (head.next == tail) {
            return null;
        }
        return remove(tail.prev).handler();
    }

    @Override
    public ChannelPipeline replace(ChannelHandler oldHandler, String newName, ChannelHandler newHandler) {
        replace(getContextOrDie(oldHandler), newName, newHandler);
        return this;
    }

    @Override
    public ChannelHandler replace(String oldName, String newName, ChannelHandler newHandler) {
        return replace(getContextOrDie(oldName), newName, newHandler);
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T extends ChannelHandler> T replace(
            Class<T> oldHandlerType, String newName, ChannelHandler newHandler) {
        return (T) replace(getContextOrDie(oldHandlerType), newName, newHandler);
    }

    private ChannelHandler replace(
            final AbstractChannelHandlerContext ctx, String newName, ChannelHandler newHandler) {

        assert ctx != head && ctx != tail;

        if (newName == null) {
            newName = ctx.name();
        } else if (!ctx.name().equals(newName)) {
            newName = filterName(newName, newHandler);
        }

        final AbstractChannelHandlerContext newCtx =
                new DefaultChannelHandlerContext(null, ctx.invoker, newName, newHandler);

        replace0(ctx, newName, newCtx);
        return ctx.handler();
    }

    private void replace0(AbstractChannelHandlerContext oldCtx, String newName,
                          AbstractChannelHandlerContext newCtx) {
        checkMultiplicity(newCtx);

        AbstractChannelHandlerContext prev = oldCtx.prev;
        AbstractChannelHandlerContext next = oldCtx.next;
        newCtx.prev = prev;
        newCtx.next = next;

        // Finish the replacement of oldCtx with newCtx in the linked list.
        // Note that this doesn't mean events will be sent to the new handler immediately
        // because we are currently at the event handler thread and no more than one handler methods can be invoked
        // at the same time (we ensured that in replace().)
        prev.next = newCtx;
        next.prev = newCtx;




        // update the reference to the replacement so forward of buffered content will work correctly
        oldCtx.prev = newCtx;
        oldCtx.next = newCtx;


        name2ctx.put(newName, newCtx);

        // Invoke newHandler.handlerAdded() first (i.e. before oldHandler.handlerRemoved() is invoked)
        // because callHandlerRemoved() will trigger inboundBufferUpdated() or flush() on newHandler and those
        // event handlers must be called after handlerAdded().
//        callHandlerAdded(newCtx);
//        callHandlerRemoved(oldCtx);
    }

    private static void checkMultiplicity(ChannelHandlerContext ctx) {
        ChannelHandler handler = ctx.handler();
        if (handler instanceof ChannelHandlerAdapter) {
            ChannelHandlerAdapter h = (ChannelHandlerAdapter) handler;
            if (!h.isSharable() && h.added) {
                return;
            }
            h.added = true;
        }
    }

    private void callHandlerAdded(final AbstractChannelHandlerContext ctx) {
        callHandlerAdded0(ctx);
    }

    private void callHandlerAdded0(final AbstractChannelHandlerContext ctx) {
        try {
            ctx.handler().handlerAdded(ctx);
        } catch (Exception e) {}
    }

    private void callHandlerRemoved(final AbstractChannelHandlerContext ctx) {
        callHandlerRemoved0(ctx);
    }

    private void callHandlerRemoved0(final AbstractChannelHandlerContext ctx) {
        // Notify the complete removal.
        try {
            ctx.handler().handlerRemoved(ctx);
        } catch (Exception e) {}
        ctx.setRemoved();
    }


    @Override
    public ChannelHandler first() {
        ChannelHandlerContext first = firstContext();
        if (first == null) {
            return null;
        }
        return first.handler();
    }

    @Override
    public ChannelHandlerContext firstContext() {
        AbstractChannelHandlerContext first = head.next;
        if (first == tail) {
            return null;
        }
        return head.next;
    }

    @Override
    public ChannelHandler last() {
        AbstractChannelHandlerContext last = tail.prev;
        if (last == head) {
            return null;
        }
        return last.handler();
    }

    @Override
    public ChannelHandlerContext lastContext() {
        AbstractChannelHandlerContext last = tail.prev;
        if (last == head) {
            return null;
        }
        return last;
    }

    @Override
    public ChannelHandler get(String name) {
        ChannelHandlerContext ctx = context(name);
        if (ctx == null) {
            return null;
        } else {
            return ctx.handler();
        }
    }

    @SuppressWarnings("unchecked")
    @Override
    public <T extends ChannelHandler> T get(Class<T> handlerType) {
        ChannelHandlerContext ctx = context(handlerType);
        if (ctx == null) {
            return null;
        } else {
            return (T) ctx.handler();
        }
    }

    @Override
    public ChannelHandlerContext context(String name) {
        if (name == null) {
            return null;
        }

        AbstractChannelHandlerContext ctx = head.next;
        for (;;) {
            if (ctx == null) {
                return null;
            }
            if (ctx.name().equals(name))
                return ctx;
            ctx = ctx.next;
        }
//        return name2ctx.get(name);
    }

    @Override
    public ChannelHandlerContext context(ChannelHandler handler) {
        if (handler == null) {
            return null;
        }

        AbstractChannelHandlerContext ctx = head.next;
        for (;;) {

            if (ctx == null) {
                return null;
            }

            if (ctx.handler() == handler) {
                return ctx;
            }

            ctx = ctx.next;
        }
    }

    @Override
    public ChannelHandlerContext context(Class<? extends ChannelHandler> handlerType) {
        if (handlerType == null) {
            return null;
        }

        AbstractChannelHandlerContext ctx = head.next;
        for (;;) {
            if (ctx == null) {
                return null;
            }
            if (handlerType.isAssignableFrom(ctx.handler().getClass())) {
                return ctx;
            }
            ctx = ctx.next;
        }
    }

    @Override
    public List<String> names() {
        List<String> list = new List<String>();
        AbstractChannelHandlerContext ctx = head.next;
        for (;;) {
            if (ctx == null) {
                return list;
            }
            list.add(ctx.name());
            ctx = ctx.next;
        }
    }


    /**
     * Returns the {@link String} representation of this pipeline.
     */
    @Override
    public String toString() {
        StringBuilder buf = new StringBuilder()
                .append("DefaultChannelPipeline")
                .append('{');
        AbstractChannelHandlerContext ctx = head.next;
        for (;;) {
            if (ctx == tail) {
                break;
            }

            buf.append('(')
                    .append(ctx.name())
                    .append(" = ")
                    .append(ctx.handler().getClass().getName())
                    .append(')');

            ctx = ctx.next;
            if (ctx == tail) {
                break;
            }

            buf.append(", ");
        }
        buf.append('}');
        return buf.toString();
    }

    @Override
    public ChannelPipeline fireChannelRegistered() {
        head.fireChannelRegistered();
        return this;
    }

    @Override
    public ChannelPipeline fireChannelUnregistered() {
        head.fireChannelUnregistered();

        // Remove all handlers sequentially if channel is closed and unregistered.
        if (!channel.isOpen()) {
            destroy();
        }
        return this;
    }

    /**
     * Removes all handlers from the pipeline one by one from tail (exclusive) to head (exclusive) to trigger
     * handlerRemoved().
     *
     * Note that we traverse up the pipeline ({@link #destroyUp(AbstractChannelHandlerContext)})
     * before traversing down ({@link #destroyDown(Thread, AbstractChannelHandlerContext)}) so that
     * the handlers are removed after all events are handled.
     *
     * See: https://github.com/netty/netty/issues/3156
     */
    private void destroy() {
//        destroyUp(head.next, false);
    }

    private void destroyUp(AbstractChannelHandlerContext ctx, boolean inEventLoop) {
//        final AbstractChannelHandlerContext tail = this.tail;
//        for (;;) {
//            if (ctx == tail) {
//                destroyDown(tail.prev, inEventLoop);
//                break;
//            }
//            final AbstractChannelHandlerContext finalCtx = ctx;
//            destroyUp(finalCtx, true);
//
//            ctx = ctx.next;
//            inEventLoop = false;
//        }
    }

    private void destroyDown(AbstractChannelHandlerContext ctx, boolean inEventLoop) {
        // We have reached at tail; now traverse backwards.
        final AbstractChannelHandlerContext head = this.head;
        for (;;) {
            if (ctx == head) {
                break;
            }
            remove0(ctx);
            ctx = ctx.prev;
        }
    }

    public ChannelPipeline fireChannelActive() {
        head.fireChannelActive();

        if (channel.config().isAutoRead()) {
            channel.read();
        }

        return this;
    }

    public ChannelPipeline fireChannelInactive() {
        head.fireChannelInactive();
        return this;
    }

    public ChannelPipeline fireExceptionCaught(Throwable cause) {
        head.fireExceptionCaught(cause);
        return this;
    }

    public ChannelPipeline fireUserEventTriggered(Object event) {
        head.fireUserEventTriggered(event);
        return this;
    }

    public ChannelPipeline fireChannelRead(Object msg) {
        head.fireChannelRead(msg);
        return this;
    }

    public ChannelPipeline fireChannelReadComplete() {
        head.fireChannelReadComplete();
        if (channel.config().isAutoRead()) {
            read();
        }
        return this;
    }

    public ChannelPipeline fireChannelWritabilityChanged() {
        head.fireChannelWritabilityChanged();
        return this;
    }

    public ChannelPromise bind(SocketAddress localAddress) {
        return tail.bind(localAddress);
    }

    public ChannelPromise connect(SocketAddress remoteAddress) {
        return tail.connect(remoteAddress);
    }

    public ChannelPromise connect(SocketAddress remoteAddress, SocketAddress localAddress) {
        return tail.connect(remoteAddress, localAddress);
    }

    public ChannelPromise disconnect() {
        return tail.disconnect();
    }

    public ChannelPromise close() {
        return tail.close();
    }

    public ChannelPromise deregister() {
        return tail.deregister();
    }

    public ChannelPipeline flush() {
        tail.flush();
        return this;
    }

    public ChannelPromise bind(SocketAddress localAddress, ChannelPromise promise) {
        return tail.bind(localAddress, promise);
    }

    public ChannelPromise connect(SocketAddress remoteAddress, ChannelPromise promise) {
        return tail.connect(remoteAddress, promise);
    }

    public ChannelPromise connect(SocketAddress remoteAddress, SocketAddress localAddress, ChannelPromise promise) {
        return tail.connect(remoteAddress, localAddress, promise);
    }

    public ChannelPromise disconnect(ChannelPromise promise) {
        return tail.disconnect(promise);
    }

    public ChannelPromise close(ChannelPromise promise) {
        return tail.close(promise);
    }

    public ChannelPromise deregister(ChannelPromise promise) {
        return tail.deregister(promise);
    }

    public ChannelPipeline read() {
        tail.read();
        return this;
    }

    public ChannelPromise write(Object msg) {
        return tail.write(msg);
    }

    public ChannelPromise write(Object msg, ChannelPromise promise) {
        return tail.write(msg, promise);
    }

    public ChannelPromise writeAndFlush(Object msg, ChannelPromise promise) {
        return tail.writeAndFlush(msg, promise);
    }

    public ChannelPromise writeAndFlush(Object msg) {
        return tail.writeAndFlush(msg);
    }

    public String filterName(String name, ChannelHandler handler) {
        if (name2ctx.containsKey(name)) {
            return null;
        }

        return name;
    }

    private AbstractChannelHandlerContext getContextOrDie(String name) {
        AbstractChannelHandlerContext ctx = (AbstractChannelHandlerContext) context(name);
        if (ctx == null) {
            return null;
        } else {
            return ctx;
        }
    }

    private AbstractChannelHandlerContext getContextOrDie(ChannelHandler handler) {
        AbstractChannelHandlerContext ctx = (AbstractChannelHandlerContext) context(handler);
        if (ctx == null) {
            return null;
        } else {
            return ctx;
        }
    }

    private AbstractChannelHandlerContext getContextOrDie(Class<? extends ChannelHandler> handlerType) {
        AbstractChannelHandlerContext ctx = (AbstractChannelHandlerContext) context(handlerType);
        if (ctx == null) {
            return null;
        } else {
            return ctx;
        }
    }

    // A special catch-all handler that handles both bytes and messages.
    public static final class TailContext extends AbstractChannelHandlerContext implements ChannelInboundHandler {

        private static final String TAIL_NAME = "t";

        public TailContext(DefaultChannelPipelineNew pipeline) {
            super(pipeline, null, TAIL_NAME, true, false);
        }

        @Override
        public ChannelHandler handler() {
            return this;
        }

        @Override
        public void channelRegistered(ChannelHandlerContext ctx) throws Exception { }

        @Override
        public void channelUnregistered(ChannelHandlerContext ctx) throws Exception { }

        @Override
        public void channelActive(ChannelHandlerContext ctx) throws Exception { }

        @Override
        public void channelInactive(ChannelHandlerContext ctx) throws Exception { }

        public void channelWritabilityChanged(ChannelHandlerContext ctx) throws Exception { }

        @Override
        public void handlerAdded(ChannelHandlerContext ctx) throws Exception { }

        @Override
        public void handlerRemoved(ChannelHandlerContext ctx) throws Exception { }

        @Override
        public void userEventTriggered(ChannelHandlerContext ctx, Object evt) throws Exception {
            // This may not be a configuration error and so don't log anything.
            // The event may be superfluous for the current pipeline configuration.
        }

        @Override
        public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) throws Exception {
        }

        @Override
        public void channelRead(ChannelHandlerContext ctx, Object msg) throws Exception {
        }

        @Override
        public void channelReadComplete(ChannelHandlerContext ctx) throws Exception { }

        @Override
        public boolean equals(Object o) {
            if (!(o instanceof AbstractChannelHandlerContext))
                return false;
            AbstractChannelHandlerContext other = (AbstractChannelHandlerContext) o;
            return Utils.obj_equals(name, other.name);
        }
    }

    public static final class HeadContext extends AbstractChannelHandlerContext implements ChannelOutboundHandler {

        private static final String HEAD_NAME = "h";


        public HeadContext(DefaultChannelPipelineNew pipeline) {
            super(pipeline, null, HEAD_NAME, false, true);
        }

        @Override
        public ChannelHandler handler() {
            return this;
        }

        @Override
        public void handlerAdded(ChannelHandlerContext ctx) throws Exception { }

        @Override
        public void handlerRemoved(ChannelHandlerContext ctx) throws Exception { }

        @Override
        public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) throws Exception {
            ctx.fireExceptionCaught(cause);
        }

        @Override
        public void bind(
                ChannelHandlerContext ctx, SocketAddress localAddress, ChannelPromise promise)
                throws Exception {
        }

        @Override
        public void connect(
                ChannelHandlerContext ctx,
                SocketAddress remoteAddress, SocketAddress localAddress,
                ChannelPromise promise) throws Exception {
        }

        @Override
        public void disconnect(ChannelHandlerContext ctx, ChannelPromise promise) throws Exception {
        }

        @Override
        public void close(ChannelHandlerContext ctx, ChannelPromise promise) throws Exception {
        }

        @Override
        public void deregister(ChannelHandlerContext ctx, ChannelPromise promise) throws Exception {
        }

        @Override
        public void read(ChannelHandlerContext ctx) {
        }

        @Override
        public void write(ChannelHandlerContext ctx, Object msg, ChannelPromise promise) throws Exception {
        }

        @Override
        public void flush(ChannelHandlerContext ctx) throws Exception {
        }

        @Override
        public boolean equals(Object o) {
            if (!(o instanceof AbstractChannelHandlerContext))
                return false;
            AbstractChannelHandlerContext other = (AbstractChannelHandlerContext) o;
            return Utils.obj_equals(name, other.name);
        }

    }
}