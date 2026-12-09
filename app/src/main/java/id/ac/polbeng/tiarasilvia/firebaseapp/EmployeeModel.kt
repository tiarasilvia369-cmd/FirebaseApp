package id.ac.polbeng.tiarasilvia.firebaseapp

import org.valiktor.functions.hasDigits
import org.valiktor.functions.hasSize
import org.valiktor.functions.isBetween
import org.valiktor.functions.isEmail
import org.valiktor.functions.isPositive
import org.valiktor.validate

data class EmployeeModel(
    var empID: String? = null,
    var empName: String? = null,
    var empEmail: String? = null,
    var empAge: Int? = null,
    var empSalary: Long? = null
) {
    init {
        validate(this) {
            validate(EmployeeModel::empName).hasSize(min = 3, max = 30)
            validate(EmployeeModel::empEmail).isEmail()
            validate(EmployeeModel::empAge).isPositive().isBetween(17, 55)
            validate(EmployeeModel::empSalary).isPositive().hasDigits(min = 6, max = 10)
        }
    }
}