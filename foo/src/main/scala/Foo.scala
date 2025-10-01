case class Foo(value: Int)

object Foo extends Bar[Foo](_.value)
