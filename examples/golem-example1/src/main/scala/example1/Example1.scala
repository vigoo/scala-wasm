package helloworld

import scala.scalajs.js
import scala.scalajs.{component => cm}
import scala.scalajs.component._
import scala.scalajs.component.annotation._
import scala.scalajs.component.unsigned._

import java.util.Optional

object Example1 {
  @ComponentExport("golem:agent/guest", "initialize")
  def initialize(): cm.Result[Unit, AgentError] = {
    println("Agent initialized")
    new cm.Ok(())
  }

  @ComponentExport("golem:agent/guest", "invoke")
  def invoke(methodName: String, input: DataValue): cm.Result[DataValue, AgentError] = {
    println(s"Invoking method $methodName with input $input")
    ???
  }

  @ComponentExport("golem:agent/guest", "get-definition")
  def getDefinition(): AgentType = {
    println("Returning the initialized agent's type")
    ???
  }

  @ComponentExport("golem:agent/guest", "discover-agent-types")
  def discoverAgentTypes(): cm.Result[Array[AgentType], AgentError] = {
    println("Returning registered agent types")
    new cm.Ok(Array.empty)
  }
}

@ComponentRecord
final case class ValueAndType(value: WitValue, typ: WitType)

@ComponentRecord
final case class AgentType(`type-name`: String, description: String, constructor: AgentConstructor, methods: Array[AgentMethod], dependencies: Array[AgentDependency])

@ComponentRecord
final case class AgentDependency(`type-name`: String, description: Optional[String], constructor: AgentConstructor, methods: Array[AgentMethod])

@ComponentRecord
final case class AgentMethod(name: String, description: String, `prompt-hint`: String, `input-schema`: DataSchema, `output-schema`: DataSchema)

@ComponentRecord
final case class AgentConstructor(name: Optional[String], description: String, `prompt-hint`: Optional[String], `input-schema`: DataSchema)

sealed trait DataSchema extends cm.Variant
object DataSchema {
  final case class Tuple(val value: Array[(String, ElementSchema)]) extends DataSchema {
    val _index = 0
    type T = Array[(String, ElementSchema)]
  }

  final case class Multimodal(val value: Array[(String, ElementSchema)]) extends DataSchema {
    val _index = 1
    type T = Array[(String, ElementSchema)]
  }
}

sealed trait DataValue extends cm.Variant
object DataValue {
  final case class Tuple(val value: Array[ElementValue]) extends DataValue {
    val _index = 0
    type T = Array[ElementValue]
  }

  final case class Multimodal(val value: Array[(String, ElementValue)]) extends DataValue {
    val _index = 1
    type T = Array[(String, ElementValue)]
  }
}

sealed trait ElementSchema extends cm.Variant
object ElementSchema {
  final case class ComponentModel(val value: WitType) extends ElementSchema {
    val _index = 0
    type T = WitType
  }

  final case class UnstructuredText(val value: TextDescriptor) extends ElementSchema {
    val _index = 1
    type T = TextDescriptor
  }

  final case class UnstructuredBinary(val value: BinaryDescriptor) extends ElementSchema {
    val _index = 2
    type T = BinaryDescriptor
  }
}

sealed trait ElementValue extends cm.Variant
object ElementValue {
  final case class ComponentModel(val value: WitValue) extends ElementValue {
    val _index = 0
    type T = WitValue
  }

  final case class UnstructuredText(val value: TextReference) extends ElementValue {
    val _index = 1
    type T = TextReference
  }

  final case class UnstructuredBinary(val value: BinaryReference) extends ElementValue {
    val _index = 2
    type T = BinaryReference
  }
}

@ComponentRecord
final case class TextType(`language-code`: String)

sealed trait TextReference extends cm.Variant
object TextReference {
  final case class Url(val value: String) extends TextReference {
    val _index = 0
    type T = String
  }

  final case class Inline(val value: TextSource) extends TextReference {
    val _index = 1
    type T = TextSource
  }
}

@ComponentRecord
final case class TextSource(data: String, `text-type`: Optional[TextType])

@ComponentRecord
final case class TextDescriptor(restrictions: Optional[Array[TextType]])

@ComponentRecord
final case class BinaryDescriptor(restrictions: Optional[Array[BinaryType]])

@ComponentRecord
final case class BinaryType(`mime-type`: String)

sealed trait BinaryReference extends cm.Variant
object BinaryReference {
  final case class Url(val value: String) extends BinaryReference {
    val _index = 0
    type T = String
  }

  final case class Inline(val value: BinarySource) extends BinaryReference {
    val _index = 1
    type T = BinarySource
  }
}

@ComponentRecord
final case class BinarySource(data: Array[UByte], `binary-type`: BinaryType)

sealed trait AgentError extends cm.Variant
object AgentError{
  final class InvalidInput(val value: String) extends AgentError {
    val _index = 0
    type T = String
  }

  final class InvalidMethod(val value: String) extends AgentError {
    val _index = 1
    type T = String
  }

  final class InvalidType(val value: String) extends AgentError {
    val _index = 2
    type T = String
  }

  final class InvalidAgentId(val value: String) extends AgentError {
    val _index = 3
    type T = String
  }

  final class CustomError(val value: ValueAndType) extends AgentError {
    val _index = 4;
    type T = ValueAndType
  }
}

@ComponentRecord
final case class WitValue(nodes: Array[WitNode])

sealed trait WitNode extends cm.Variant
object WitNode {
  final case object DummyElement extends WitNode {
    val value = ()
    val _index = 0
    type T = Unit
  }
}
//object WitNode {
//  final case class RecordValue(value: Array[Int]) extends WitNode {
//    val _index = 0
//    type T = Array[Int]
//  }
//
//  final case class VariantValue(value: (Int, Optional[Int])) extends WitNode {
//    val _index = 1
//    type T = (Int, Optional[Int])
//  }
//
//  final case class EnumValue(value: Int) extends WitNode {
//    val _index = 2
//    type T = Int
//  }
//
//  final case class FlagsValue(value: Array[Boolean]) extends WitNode {
//    val _index = 3
//    type T = Array[Boolean]
//  }
//
//  final case class TupleValue(value: Array[Int]) extends WitNode {
//    val _index = 4
//    type T = Array[Int]
//  }
//
//  final case class ListValue(value: Array[Int]) extends WitNode {
//    val _index = 5
//    type T = Array[Int]
//  }
//
//  final case class OptionValue(value: Optional[Int]) extends WitNode {
//    val _index = 6
//    type T = Optional[Int]
//  }
//
//  final case class ResultValue(value: Either[Optional[Int], Optional[Int]]) extends WitNode {
//    val _index = 7
//    type T = Either[Optional[Int], Optional[Int]]
//  }
//
//  final case class PrimU8(value: UByte) extends WitNode {
//    val _index = 8
//    type T = UByte
//  }
//
//  final case class PrimU16(value: UShort) extends WitNode {
//    val _index = 9
//    type T = UShort
//  }
//
//  final case class PrimU32(value: UInt) extends WitNode {
//    val _index = 10
//    type T = UInt
//  }
//
//  final case class PrimU64(value: ULong) extends WitNode {
//    val _index = 11
//    type T = ULong
//  }
//
//  final case class PrimS8(value: Byte) extends WitNode {
//    val _index = 12
//    type T = Byte
//  }
//
//  final case class PrimS16(value: Short) extends WitNode {
//    val _index = 13
//    type T = Short
//  }
//
//  final case class PrimS32(value: Int) extends WitNode {
//    val _index = 14
//    type T = Int
//  }
//
//  final case class PrimS64(value: Long) extends WitNode {
//    val _index = 15
//    type T = Long
//  }
//
//  final case class PrimFloat32(value: Float) extends WitNode {
//    val _index = 16
//    type T = Float
//  }
//
//  final case class PrimFloat64(value: Double) extends WitNode {
//    val _index = 17
//    type T = Double
//  }
//
//  final case class PrimChar(value: Char) extends WitNode {
//    val _index = 18
//    type T = Char
//  }
//
//  final case class PrimBool(value: Boolean) extends WitNode {
//    val _index = 19
//    type T = Boolean
//  }
//
//  final case class PrimString(value: String) extends WitNode {
//    val _index = 20
//    type T = String
//  }
//
//  final case class Handle(value: (String, Long)) extends WitNode {
//    val _index = 21
//    type T = (String, Long)
//  }
//}

@ComponentRecord
final case class WitType(nodes: Array[NamedWitTypeNode])

sealed trait ResourceMode extends cm.Enum
object ResourceMode {
  final case object Owned extends ResourceMode {
    val _index = 0
  }

  final case object Borrowed extends ResourceMode {
    val _index = 1
  }
}

@ComponentRecord
final case class NamedWitTypeNode(name: Optional[String], owner: Optional[String], `type`: WitTypeNode)

sealed trait WitTypeNode extends cm.Variant
object WitTypeNode {
  final case object DummyElement extends WitTypeNode {
    val value = ()
    val _index = 0
    type T = Unit
  }
}

//object WitTypeNode {
//  final case class RecordType(value: Array[(String, Int)]) extends WitTypeNode {
//    val _index = 0
//    type T = Array[(String, Int)]
//  }
//

//  final case class VariantType(value: Array[(String, Optional[Int])]) extends WitTypeNode {
//    val _index = 1
//    type T = Array[(String, Optional[Int])]
//  }

//  final case class EnumType(value: Array[String]) extends WitTypeNode {
//    val _index = 2
//    type T = Array[String]
//  }

//  final case class FlagsType(value: Array[String]) extends WitTypeNode {
//    val _index = 3
//    type T = Array[String]
//  }

//  final case class TupleType(value: Array[Int]) extends WitTypeNode {
//    val _index = 4
//    type T = Array[Int]
//  }

//  final case class ListType(value: Int) extends WitTypeNode {
//    val _index = 5
//    type T = Int
//  }
//
//  final case class OptionType(value: Int) extends WitTypeNode {
//    val _index = 6
//    type T = Int
//  }

//  final case class ResultType(value: (Optional[Int], Optional[Int])) extends WitTypeNode {
//    val _index = 7
//    type T = (Optional[Int], Optional[Int])
//  }
//
//  final case object PrimU8Type extends WitTypeNode {
//    val value = ()
//    val _index = 8
//    type T = Unit
//  }
//
//  final case object PrimU16Type extends WitTypeNode {
//    val value = ()
//    val _index = 9
//    type T = Unit
//  }
//
//  final case object PrimU32Type extends WitTypeNode {
//    val value = ()
//    val _index = 10
//    type T = Unit
//  }
//
//  final case object PrimU64Type extends WitTypeNode {
//    val value = ()
//    val _index = 11
//    type T = Unit
//  }
//
//  final case object PrimS8Type extends WitTypeNode {
//    val value = ()
//    val _index = 12
//    type T = Unit
//  }
//
//  final case object PrimS16Type extends WitTypeNode {
//    val value = ()
//    val _index = 13
//    type T = Unit
//  }
//
//  final case object PrimS32Type extends WitTypeNode {
//    val value = ()
//    val _index = 14
//    type T = Unit
//  }
//
//  final case object PrimS64Type extends WitTypeNode {
//    val value = ()
//    val _index = 15
//    type T = Unit
//  }
//
//  final case object PrimF32Type extends WitTypeNode {
//    val value = ()
//    val _index = 16
//    type T = Unit
//  }
//
//  final case object PrimF64Type extends WitTypeNode {
//    val value = ()
//    val _index = 17
//    type T = Unit
//  }
//
//  final case object PrimCharType extends WitTypeNode {
//    val value = ()
//    val _index = 18
//    type T = Unit
//  }
//
//  final case object PrimBoolType extends WitTypeNode {
//    val value = ()
//    val _index = 19
//    type T = Unit
//  }
//
//  final case object PrimStringType extends WitTypeNode {
//    val value = ()
//    val _index = 20
//    type T = Unit
//  }

  // NOTE: this crashes the compiler
//  final case class HandleType(value: (ULong, ResourceMode)) extends WitTypeNode {
//    val _index = 21
//    type T = (ULong, ResourceMode)
//  }
//}