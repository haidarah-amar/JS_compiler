
/*
let name = "Reem";
let n='reem';
let a = 'It\'s a "beautiful" day';
let b = "It's a beautiful day";
let message = "abc \
cd";
let message2='compile \
compiler';
let message3="";
let message4='"';
let test = 10 & 20;
/*
let message3="";
let message4='"';
let test = 10 & 20;
let hex1=0xFF;
let hex2=0x10;
let oct1=Oo17;
let oct2=Oo70;
let bin1=0b101;
let bin2=0b1101;
let float1=12.5;
let float2=.75;
let float3=10e3;
let float4=2.5e-2;
let dec1=123;
let dec2=500;
let num1=1_000;
let num2=123_256_789;
let num2=123_256_789;
let num3=12_000.50;
let num4=0xff_ff;
let num5=0b1010_1010;
let num6=Oo7_4;
let big1 = 123n;
let big2 = 999999999999999n;
let big3 = 0xFFn;
let big4 = 0b1010n;
let big5 = 0o77n;
let regex1 = /abc/;
let result = 10 / 2;
let regex2 = /abc/gi;
let regex3 = /[a-z]+/i;
let regex4 = /\d+/g;
// let regex5 = /abc/z;
let regex6 = /abc/gg;
let regex7 = /abc/ii;
let regex8 = /abc/uv;


let a = foo + /abc/;
let b = foo - /abs/;
let c = foo++ / 2;
let d=foo * /abc/;
let b1 = foo + -4;
let b3= foo -9;
let b = foo - /abc/;
let a = foo + bar;
let b = foo / 2;
let c = foo++ / 3;
let yy=foo / /abc/;
let g=foo /3;
let a7 = foo % /abc/ ;
let q1=foo ** /abc/;
let q2=foo ** 2;
let a = foo + true;
let b = foo + null;
let c = foo + (bar);
let a = foo + ((bar));
let b = foo + (true);
let c = foo + (bar + 5);
let b6 = foo + (bar / 2);
let x = foo += /abc/;
let y = foo /= 2;
let z = foo -= 5;
foo -= /abc/;
foo *= /xyz/;
foo /= 2;
foo %= /test/;
const test = () => /abc/;
foo , /abc/;
foo , 6;
let x = condition ? foo : /abc/;
foo ++ ;
return 32;
return /qa/;
let x = condition ? /abc/ : /xyz/;
let a = `Hello
How are you?
Welcome`;
let message = `Hello ${user}`;
let message1 = `Result: ${foo({a: 10})}`;
let price = `Price: $100`;
let mes = `Hello ${Welcome ${user}}`;

this.name + 5;
-x;
typeof student.name;
student++;
student--;

a * b ** c;
a + b * c;
a - b - c;
a / b / c;
2  3  2;

(a + b) / c;
(a + b) * c;
a * (b + c);
((a + b));

a < b;
a > b;
a <= b;
a >= b;
a == b;
a != b;
a === b;
a !== b;

a && b;
a || b;
a && b || c;
a || b && c;

a ? b : c;
age >= 18 ? a : b;
a ? b : c ? d : e;

a = b;
a = b = c;
a += 5;
a -= 2;
a *= 3;
a /= 2;
a %= 4;

foo + bar;
foo + true;
foo + null;
foo + (bar);
foo + ((bar));
foo + (true);
foo + (bar + 5);
foo + (bar / 2);

foo + /abc/;
foo - /abc/;
foo * /abc/;
foo / /abc/;
foo % /abc/;
foo ** /abc/;

foo++ / 2;
foo++ / 3;

foo += /abc/;
foo -= /abc/;
foo *= /xyz/;
foo /= 2;
foo %= /test/;

a + b * c - d / e;
a > b && c < d;
!a && b || c;
(a + b) * (c - d);
a + b > c * d && x != y;

*/

/*
// ==========================================
// 1. Simple Function Declaration
// ==========================================
function greet(name) {
    return name;
}


// ==========================================
// 2. Multiple Parameters and Expressions
// ==========================================
function calculate(a, b, c) {
    let result = a + b * c;
    return result;
}


// ==========================================
// 3. Recursive Function
// ==========================================
function factorial(n) {
    return n * factorial(n - 1);
}


// ==========================================
// 4. Nested Functions
// ==========================================
function outer(a) {
    function middle(b) {
        function inner(c) {
            return a + b + c;
        }
        return inner(5);
    }
    return middle(10);
}


// ==========================================
// 5. Anonymous Function
// ==========================================
let multiply = function(a, b) {
    return a * b;
};


// ==========================================
// 6. IIFE
// ==========================================
(function(message) {
    let result = message;
    return result;
})("Hello");


// ==========================================
// 7. Higher-Order Function
// ==========================================
function execute(operation, a, b) {
    return operation(a, b);
}

function add(x, y) {
    return x + y;
}

let total = execute(add, 10, 20);


// ==========================================
// 8. Callback Function
// ==========================================
function processData(callback) {
    let value = 100;
    return callback(value);
}

let processed = processData(function(x) {
    return x * 2;
});


// ==========================================
// 9. Function Returning Another Function
// ==========================================
function createMultiplier(factor) {
    return function(number) {
        return number * factor;
    };
}

let double = createMultiplier(2);
let result = double(10);


// ==========================================
// 10. Async Function Declaration
// ==========================================
async function fetchData() {
    let response = await getData();
    let processed = await processData(response);
    return processed;
}


// ==========================================
// 11. Async Anonymous Function
// ==========================================
let loadData = async function(url) {
    let response = await getData(url);
    return response;
};


// ==========================================
// 12. Generator Function
// ==========================================
function* generateNumbers() {
    yield 1;
    yield 2;
    yield 3;
    return 4;
}


// ==========================================
// 13. Generator Delegation
// ==========================================
function* firstGenerator() {
    yield 10;
    yield 20;
}

function* secondGenerator() {
    yield* firstGenerator();
    yield 30;
}


// ==========================================
// 14. Yield Assignment
// ==========================================
function* generator() {
    let value = yield 100;
    return value;
}


// ==========================================
// 15. Member Access and Chained Function Calls
// ==========================================
function calculateResult(a, b) {
    return calculator.operations.add(a, b);
}

let finalResult = calculateResult(5, 10);
*/

/*

// ==========================================
// 1. Deep Recursion + Nested Function Calls
// ==========================================
function calculateFactorial(n) {
    function multiply(a, b) {
        return a * b;
    }

    return n <= 1 ? 1 : multiply(n, calculateFactorial(n - 1));
}


// ==========================================
// 2. Multiple Functions + Chained Calls
// ==========================================
function getCalculator() {
    return calculator.operations.add;
}

function executeCalculation(a, b) {
    return getCalculator()(a, b);
}


// ==========================================
// 3. Function Returning Anonymous Function
// ==========================================
function createOperation(operator) {
    return function(a, b) {
        return operator(a, b);
    };
}

function addition(x, y) {
    return x + y;
}

let operation = createOperation(addition);
let result = operation(10, 20);


// ==========================================
// 4. IIFE Returning Another Function
// ==========================================
let multiplier = (function(factor) {
    return function(number) {
        return number * factor;
    };
})(5);

let answer = multiplier(10);


// ==========================================
// 5. Higher-Order Function with Nested Callback
// ==========================================
function process(operation, callback, value) {
    let result = operation(value);
    return callback(result);
}

let finalValue = process(
    function(x) {
        return x * 2;
    },
    function(x) {
        return x + 10;
    },
    5
);


// ==========================================
// 6. Complex Operator Precedence in Function
// ==========================================
function evaluate(a, b, c, d) {
    let result = a + b * c - d / 2;
    let condition = result > 10 && a != b || c == d;
    return condition ? result ** 2 : result;
}


// ==========================================
// 7. Chained Member Access and Function Calls
// ==========================================
function getResult(a, b) {
    return system.engine.calculator.compute(a, b).value;
}


// ==========================================
// 8. Async Function with Multiple Await Calls
// ==========================================
async function loadUserData(id) {
    let user = await getUser(id);
    let profile = await getProfile(user);
    let settings = await getSettings(profile);

    return settings;
}


// ==========================================
// 9. Async Function with Anonymous Callback
// ==========================================
async function processAsync(value) {
    let result = await calculate(value);

    return await function(x) {
        return x * 2;
    }(result);
}


// ==========================================
// 10. Async Anonymous Function Returning Function
// ==========================================
let asyncOperation = async function(value) {
    let result = await getData(value);

    return function(multiplier) {
        return result * multiplier;
    };
};


// ==========================================
// 11. Generator with Nested Function
// ==========================================
function* generateValues(start) {
    function nextValue(value) {
        return value + 1;
    }

    yield start;
    yield nextValue(start);
    yield nextValue(nextValue(start));
    return start;
}


// ==========================================
// 12. Generator Delegation + Yield Assignment
// ==========================================
function* sourceGenerator() {
    yield 10;
    yield 20;
}

function* mainGenerator() {
    let first = yield* sourceGenerator();
    let second = yield 30;

    return first + second;
}


// ==========================================
// 13. Generator with Complex Expressions
// ==========================================
function* calculateValues(a, b) {
    let result = a + b * 2;

    yield result;
    yield result ** 2;
    yield result > 10 ? result : 0;

    return result;
}


// ==========================================
// 14. Multiple Nested Anonymous Functions
// ==========================================
let complex = function(a) {
    return function(b) {
        return function(c) {
            return a + b * c;
        };
    };
};

let output = complex(2)(3)(4);


// ==========================================
// 15. Mixed Function Types
// ==========================================
function main(operation) {
    let callback = function(value) {
        return value * 2;
    };

    let result = operation(callback, 10);

    return result > 10 ? result : 0;
}

async function run() {
    let value = await getData();

    return main(function(callback, number) {
        return callback(number) + value;
    });
}
*/
// ========================================= */

// let counter = (function(initial) {
//     let value = initial;

//     return function(step) {
//         return function() {
//             value = value + step;
//             return value;
//         };
//     };
// })(0);

// let increment = counter(2);
// let firstValue = increment();
// let secondValue = increment();


// /* =========================================
//    3. Complex Arrow Function Composition
// ========================================= */

// let compose = (f, g) => (x) => f(g(x));

// let square = (x) => x * x;
// let incrementValue = (x) => x + 1;

// let composed = compose(square, incrementValue);
// let composedResult = composed(5);


// /* =========================================
//    4. Arrow Function with Block Body
// ========================================= */

// let calculate = (a, b) => {
//     let sum = a + b;
//     let product = a * b;

//     return sum + product;
// };


// /* =========================================
//    5. Default and Rest Parameters
// ========================================= */

// function configure(name = "Guest", ...options) {
//     return name;
// }


// /* =========================================
//    6. Spread Arguments
// ========================================= */

// function sum(a, b, c) {
//     return a + b + c;
// }

// let numbers = [10, 20, 30];
// let total = sum(...numbers);


// /* =========================================
//    7. Async Higher-Order Function
// ========================================= */

// async function executeAsync(operation, value) {
//     let result = await operation(value);
//     return result;
// }

// let asyncResult = executeAsync(async (x) => {
//     return x * 2;
// }, 100);


// /* =========================================
//    8. Async Arrow Function
// ========================================= */

// let fetchUser = async (id) => {
//     let user = await getUser(id);
//     let profile = await getProfile(user);

//     return profile;
// };


// /* =========================================
//    9. Async IIFE
// ========================================= */

// let startup = (async function() {
//     let config = await loadConfig();
//     let database = await connectDatabase(config);

//     return database;
// })();


// /* =========================================
//    10. Generator with Delegation and Recursion
// ========================================= */

// function* recursiveGenerator(n) {
//     if (n <= 0) {
//         yield 0;
//         return;
//     }

//     yield n;
//     yield* recursiveGenerator(n - 1);
// }


// /* =========================================
//    11. Anonymous Generator Function
// ========================================= */

// let generator = function* (start) {
//     yield start;
//     yield start + 1;
//     yield start + 2;
// };


// /* =========================================
//    12. Generator Returning a Function
// ========================================= */

// function* createGenerator() {
//     let value = yield 10;

//     return function(multiplier) {
//         return value * multiplier;
//     };
// }


// /* =========================================
//    13. Deeply Chained Function Calls
// ========================================= */

// let result = system
//     .getService()
//     .getEngine()
//     .calculate(10, 20)
//     .format()
//     .toString();


// /* =========================================
//    14. Callback with Multiple Nested Functions
// ========================================= */

// function process(data, callback) {
//     function transform(value) {
//         return value * 2;
//     }

//     return callback(transform(data));
// }

// let processed = process(10, function(value) {
//     return function(multiplier) {
//         return value * multiplier;
//     }(5);
// });


// /* =========================================
//    15. Complex Operator Precedence
// ========================================= */

// function evaluate(a, b, c, d) {
//     let result = a + b * c ** 2 - d / 2;

//     let condition =
//         result > 10 &&
//         a !== b ||
//         c === d;

//     return condition
//         ? result ** 2
//         : result / 2;
// }


// /* =========================================
//    16. Function with Conditional Expressions
// ========================================= */

// function classify(value) {
//     return value > 100
//         ? value > 500
//             ? "High"
//             : "Medium"
//         : "Low";
// }


// /* =========================================
//    17. Nested Async + Callback + Closure
// ========================================= */

// async function createProcessor(initialValue) {
//     let current = initialValue;

//     return async function(callback) {
//         let data = await getData();

//         current = callback(data, current);

//         return current;
//     };
// }


// /* =========================================
//    18. Arrow Function Returning Object
// ========================================= */

// let createUser = (name, age) => ({
//     name: name,
//     age: age
// });


// /* =========================================
//    19. Function with Template Literal
// ========================================= */

// function generateMessage(name, score) {
//     return `User ${name} achieved ${score}`;
// }


// /* =========================================
//    20. Ultimate Mixed Function Composition
// ========================================= */

// async function main(initialValue) {
//     let transformer = (x) => x * 2;

//     let processor = async function(callback, value) {
//         let data = await getData(value);

//         return callback(data);
//     };

//     let generator = function*(value) {
//         yield value;
//         yield transformer(value);
//     };

//     let result = await processor(
//         transformer,
//         initialValue
//     );

//     return result > 100
//         ? [...generator(result)]
//         : result;
// }
//------------block--------------------
// {
//     let x = 10, y = 20;
//     const z = 30;
//     var w;
// }
//
// let a = 1, b = 2;
//
// if (a < b) {
//     a = a + 1;
// } else if (a == b) {
//     b = b + 1;
// } else {
//     a = 0;
// }
//
// while (a < 5) {
//     a++;
// }
//
// do {
//     b--;
// } while (b > 0);
//
// for (let i = 0; i < 10; i++) {
//     if (i == 3) {
//         continue;
//     }
//     if (i == 7) {
//         break;
//     }
// }
//
// for (j = 0; j < 3; j++) {
//     j += 1;
// }
//
// for (const key in obj) {
//     let val = obj[key];
// }
//
// for (let [k1, k2] of items) {
//     let sum = k1 + k2;
// }
//
// for (let {id, name} of users) {
//     let label = name;
// }
//
// for (item of list) {
//     item;
// }
//
// switch (a) {
//     case 1:
//         a = 10;
//         break;
//     case 2:
//         a = 20;
//     default:
//         a = 0;
//         break;
// }


let res=5&4
let re=5|4
let x = new Error("x");
let y = new Date();
new error("x")
new Date
student instanceof person;

let name = "Reem";
let n = 'reem';
let a = 'It\'s a "beautiful" day';
let b = "It's a beautiful day";
let message = "abc \
cd";
let message2 = 'compile \
compiler';
let message3 = "";
let message4 = '"';

let hex1 = 0xFF;
let hex2 = 0x10;
let oct1 = 0o17;
let oct2 = 0o70;
let bin1 = 0b101;
let bin2 = 0b1101;

let float1 = 12.5;
let float2 = .75;
let float3 = 10e3;
let float4 = 2.5e-2;

let dec1 = 123;
let dec2 = 500;
let num1 = 1_000;
let num2 = 123_256_789;
let num3 = 12_000.50;
let num4 = 0xff_ff;
let num5 = 0b1010_1010;
let num6 = 0o7_4;

let big1 = 123n;
let big2 = 999999999999999n;
let big3 = 0xFFn;
let big4 = 0b1010n;
let big5 = 0o77n;

let regex1 = /abc/;
let division1 = 10 / 2;
let regex2 = /abc/gi;
let regex3 = /[a-z]+/i;
let regex4 = /\d+/g;

let regex5 = /abc/z;
let regex6 = /abc/gg;
let regex7 = /abc/ii;
let regex8 = /abc/uv;

let regexA = foo + /abc/;
let regexB = foo - /abs/;
let regexC = foo++ / 2;
let regexD = foo * /abc/;
let regexE = foo - 9;
let regexF = foo + bar;
let regexG = foo / 2;
let regexH = foo / /abc/;
let regexI = foo % /abc/;
let regexJ = foo ** /abc/;
let regexK = foo ** 2;

let logicalA = foo + true;
let logicalB = foo + null;
let logicalC = foo + (bar);
let logicalD = foo + ((bar));
let logicalE = foo + (true);
let logicalF = foo + (bar + 5);
let logicalG = foo + (bar / 2);

let assignA = foo += /abc/;
let assignB = foo /= 2;
let assignC = foo -= 5;
foo -= /abc/;
foo *= /xyz/;
foo /= 2;
foo %= /test/;

const regexFunction = () => /abc/;

let conditionalA = condition ? foo : /abc/;
let conditionalB = condition ? /abc/ : /xyz/;

let templateA = `Hello
How are you?
Welcome`;

let templateB = `Hello ${user}`;
let templateC = `Result: ${foo({a: 10})}`;
let templateD = `Price: $100`;
let templateE = `Hello ${Welcome} ${user}`;

this.name + 5;
-x;
typeof student.name;
student++;
student--;
++student;
--student;

a * b ** c;
a + b * c;
a - b - c;
a / b / c;

(a + b) / c;
(a + b) * c;
a * (b + c);
((a + b));

a < b;
a > b;
a <= b;
a >= b;
a == b;
a != b;
a === b;
a !== b;

a && b;
a || b;
a && b || c;
a || b && c;

a ? b : c;
age >= 18 ? a : b;
a ? b : c ? d : e;

a = b;
a = b = c;
a += 5;
a -= 2;
a *= 3;
a /= 2;
a %= 4;

a + b * c - d / e;
a > b && c < d;
!a && b || c;
(a + b) * (c - d);
a + b > c * d && x != y;

function greet(name) {
    return name;
}

function calculate(a, b, c) {
    let result = a + b * c;
    return result;
}

function factorial(n) {
    return n <= 1 ? 1 : n * factorial(n - 1);
}

function outer(a) {
    function middle(b) {
        function inner(c) {
            return a + b + c;
        }
        return inner(5);
    }
    return middle(10);
}

let multiply = function(a, b) {
    return a * b;
};

let iifeResult = (function(value) {
    return value;
})("Hello");

function execute(operation, a, b) {
    return operation(a, b);
}

function add(x, y) {
    return x + y;
}

let total = execute(add, 10, 20);

function processData(callback) {
    let value = 100;
    return callback(value);
}

let processed = processData(function(x) {
    return x * 2;
});

function createMultiplier(factor) {
    return function(number) {
        return number * factor;
    };
}

let double = createMultiplier(2);
let doubledValue = double(10);

async function fetchData() {
    let response = await getData();
    let processedData = await processData(response);
    return processedData;
}

let loadData = async function(url) {
    let response = await getData(url);
    return response;
};

function* generateNumbers() {
    yield 1;
    yield 2;
    yield 3;
    return 4;
}

function* firstGenerator() {
    yield 10;
    yield 20;
}

function* secondGenerator() {
    yield* firstGenerator();
    yield 30;
}

function* valueGenerator() {
    let value = yield 100;
    return value;
}

function calculateResult(a, b) {
    return calculator.operations.add(a, b);
}

let finalResult = calculateResult(5, 10);


function createOperation(operator) {
    return function(a, b) {
        return operator(a, b);
    };
}

function addition(x, y) {
    return x + y;
}
let operation = createOperation(addition);
let operationResult = operation(10, 20);

let multiplier = (function(factor) {
    return function(number) {
        return number * factor;
    };
})(5);

let multiplierResult = multiplier(10);

function process(operation, callback, value) {
    let result = operation(value);
    return callback(result);
}

let finalValue = process(
    function(x) {
        return x * 2;
    },
    function(x) {
        return x + 10;
    },
    5
);

function evaluate(a, b, c, d) {
    let result = a + b * c - d / 2;
    let condition = result > 10 && a != b || c == d;
    return condition ? result ** 2 : result;
}

function getCalculator() {
    return calculator.operations.add;
}

function executeCalculation(a, b) {
    return getCalculator()(a, b);
}

async function loadUserData(id) {
    let user = await getUser(id);
    let profile = await getProfile(user);
    let settings = await getSettings(profile);
    return settings;
}

function* generateValues(start) {
    function nextValue(value) {
        return value + 1;
    }

    yield start;
    yield nextValue(start);
    yield nextValue(nextValue(start));
    return start;
}

function* sourceGenerator() {
    yield 10;
    yield 20;
}

function* mainGenerator() {
    let first = yield* sourceGenerator();
    let second = yield 30;
    return first + second;
}

let complex = function(a) {
    return function(b) {
        return function(c) {
            return a + b * c;
        };
    };
};

let complexResult = complex(2)(3)(4);

let sayHi = () => "Hi";
let addNumbers = (a, b) => a + b;
let square = x => x * x;

let showMessage = () => {
    return "Welcome";
};

let asyncArrow = async () => {
    return "Done";
};

let compose = (f, g) => (x) => f(g(x));
let composed = compose(square, addNumbers);

let createUser = (userName, userAge) => ({
    name: userName,
    age: userAge
});

let generatedMessage = `User ${name} achieved ${95}`;

let mark = 85;

if (mark >= 90) {
    let grade = "A";
} else if (mark >= 70) {
    let grade = "B";
} else {
    let grade = "C";
}

if (age > 18) {
    let adult = true;
}

if (mark >= 50) {
    if (mark >= 80) {
        let evaluation = "Good";
    } else {
        let evaluation = "Pass";
    }
} else {
    let evaluation = "Fail";
}

for (let i = 0; i < 5; i++) {
    let current = i;
}

let j = 0;

while (j < 3) {
    j++;
}

let k = 0;

do {
    k++;
} while (k < 3);

for (let item of numbers) {
    let currentItem = item;
}

for (let index in student) {
    let currentIndex = index;
}

switch (age) {
    case 18:
        let category = "Young";
        break;
    case 20:
        let category2 = "Adult";
        break;
    default:
        let category3 = "Other";
}
