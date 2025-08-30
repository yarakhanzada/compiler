function render() {
        document.querySelectorAll('[data-if]').forEach(el => {
            const expr = el.getAttribute('data-if');
            try { el.style.display = eval(expr) ? '' : 'none'; } catch {}
        });
        // JS loop for: let product of state.products
        document.querySelectorAll('img[data-src]').forEach(el => {
            const expr = el.getAttribute('data-src');
            try { el.src = eval(expr); } catch{}
        });
        document.querySelectorAll('img[data-alt]').forEach(el => {
            const expr = el.getAttribute('data-alt');
            try { el.alt = eval(expr); } catch{}
        });
        document.querySelectorAll('[data-if]').forEach(el => {
            const expr = el.getAttribute('data-if');
            try { el.style.display = eval(expr) ? '' : 'none'; } catch {}
        });
        document.querySelectorAll('[data-if]').forEach(el => {
            const expr = el.getAttribute('data-if');
            try { el.style.display = eval(expr) ? '' : 'none'; } catch {}
        });
        document.querySelectorAll('img[data-src]').forEach(el => {
            const expr = el.getAttribute('data-src');
            try { el.src = eval(expr); } catch{}
        });
        document.querySelectorAll('img[data-alt]').forEach(el => {
            const expr = el.getAttribute('data-alt');
            try { el.alt = eval(expr); } catch{}
        });
        // JS loop for: let detail of selectedProduct.details
        document.querySelectorAll('[data-if]').forEach(el => {
            const expr = el.getAttribute('data-if');
            try { el.style.display = eval(expr) ? '' : 'none'; } catch {}
        });
        document.querySelector('#newproduct-name-input').value = newProduct.name;
        document.querySelector('#newproduct-image-input').value = newProduct.image;
        document.querySelector('#detailsinput-input').value = detailsInput;
}
let state ={
  products : [
{
  id: 1,
  name: 'PlayStation VR',
  image: '1.jpg',
  details: [
    "Point 1: The product is made from high-quality materials.",
    "Point 2: It includes a two-year warranty.",
    "Point 3: Free shipping is available for this product."
  ]
},{
  id: 2,
  name: 'Redmi Note 10 Pro',
  image: '2.jpg',
  details: [
    "Point 1: The product is made from high-quality materials.",
    "Point 2: It includes a two-year warranty.",
    "Point 3: Free shipping is available for this product."
  ]
},
]
};
// ExportNode generated
let activeTab = 'list';
navigateTo(activeTab);
let selectedProduct = null
let newProduct = {
name: '',
image: '',
details: []
}
let detailsInput = ''
let editingProductId = null;

function navigateTo(tab) {
    /* type of tab: "list", "details", "add" */
    activeTab = tab

    render();

}

function onProductClick(product, any) {
    selectedProduct = product

    navigateTo('details')

}

function addProduct() {
    if (!name || !image || !detailsInput) return;
        const parsedDetails = document.getElementById("details-input").value(s => s.trim());
    if (editingProductId !== null) {
        product = state.products
    state.products = state.products.find(p => p.id === editingProductId)
    let editingProductId = null
    if (product) {
            name = newProduct.name
            image = newProduct.image
            details = parsedDetails
}
    editingProductId = null
}
    else {
    const newId = products.length + 1;
    const newProd = {
id: newId,
name: newProduct.name,
image: newProduct.image,
details: parsedDetails
};
    this.state.products.push(newProd)
    }
    newProduct = {
name: '',
image: '',
details: [],
};
        detailsInput = ''

navigateTo('list')


}

function editProduct(product, any) {
    newProduct = {
name: product.name,
image: product.image,
details: [...product.details],
};
detailsInput = product.details.join(', ');
editingProductId = product.id

navigateTo('add')


}

function deleteProduct(productId) {
    /* type of productId: number */
if (confirm('Are you sure you want to delete this product?')) {
            state.products = state.products.filter(p => p.id !== productId)

    selectedProduct = null

navigateTo('list')

}
}
// bootstrap
window.state = window.state || {};
document.addEventListener('DOMContentLoaded', function(){ /* TODO: wire dynamic bindings */ });
